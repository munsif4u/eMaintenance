package com.example.emaintenance.ui.operations.site.createnewsite;

import androidx.lifecycle.*;

import com.example.emaintenance.R;
import com.example.emaintenance.data.model.*;
import com.example.emaintenance.data.repository.SiteRepository;

import java.util.*;

public class CreateSiteViewModel extends ViewModel {
    private final SiteRepository repository = new SiteRepository();
    private final String siteId = repository.newSiteId();
    private String name = "", address = "", state = "";
    private String floorNameDraft = "";
    private final MutableLiveData<List<Floor>> floors = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<Integer> editIndex = new MutableLiveData<>(-1);

    private final MutableLiveData<Integer> step = new MutableLiveData<>(1);
    private final MutableLiveData<List<String>> areas = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<List<String>> categories = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<Integer> message = new MutableLiveData<>();
    private final MutableLiveData<Boolean> loading = new MutableLiveData<>(false);
    private final MutableLiveData<Boolean> created = new MutableLiveData<>(false);

    public LiveData<Integer> getStep() { return step; }
    public LiveData<List<String>> getAreas() { return areas; }
    public LiveData<List<String>> getCategories() { return categories; }
    public LiveData<Integer> getMessage() { return message; }
    public LiveData<Boolean> getLoading() { return loading; }
    public LiveData<Boolean> getCreated() { return created; }
    private final MutableLiveData<Integer> categoryEditIndex = new MutableLiveData<>(-1);
    public LiveData<Integer> getCategoryEditIndex() { return categoryEditIndex; }
    public LiveData<List<Floor>> getFloors() { return floors; }
    public LiveData<Integer> getEditIndex() { return editIndex; }
    public String getSiteId() { return siteId; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getState() { return state; }
    public String getFloorNameDraft() { return floorNameDraft; }
    public void setFloorNameDraft(String value) { floorNameDraft = value; }
    public void messageShown() { message.setValue(null); }

    // Step 1
    public void submitInfo(String n, String a, String s) {
        name = n.trim(); address = a.trim(); state = s.trim();
        if (name.isEmpty() || address.isEmpty() || state.isEmpty()) {
            message.setValue(R.string.err_site_fields);
        } else {
            step.setValue(2);
        }
    }

    // Step 2
    public void addArea(String value) { addUnique(areas, value); }
    public void removeArea(String value) { remove(areas, value); }

    /** Loads a saved floor back into the form. Returns false if the form is in use. */
    public boolean editFloor(int index) {
        if (!floorNameDraft.trim().isEmpty() || !areas.getValue().isEmpty()) {
            return fail(R.string.err_finish_current);
        }
        Floor floor = floors.getValue().get(index);
        floorNameDraft = floor.getName();
        areas.setValue(new ArrayList<>(floor.getAreas()));
        editIndex.setValue(index);
        return true;
    }

    public boolean saveFloor(String floorName) {
        String clean = floorName.trim();
        if (clean.isEmpty()) return fail(R.string.err_floor_name);
        if (areas.getValue().isEmpty()) return fail(R.string.err_floor_areas);

        List<Floor> copy = new ArrayList<>(floors.getValue());
        int index = editIndex.getValue();
        for (int i = 0; i < copy.size(); i++) {
            if (i != index && copy.get(i).getName().equalsIgnoreCase(clean)) {
                return fail(R.string.err_floor_duplicate);
            }
        }
        Floor floor = new Floor(clean, areas.getValue());
        if (index >= 0) copy.set(index, floor);
        else copy.add(floor);

        floors.setValue(copy);
        editIndex.setValue(-1);
        areas.setValue(new ArrayList<>());
        floorNameDraft = "";
        message.setValue(R.string.floor_saved);
        return true;
    }

    public void finishFloors(String floorName) {
        boolean pending = !floorName.trim().isEmpty() || !areas.getValue().isEmpty();
        if (pending && !saveFloor(floorName)) return;
        if (floors.getValue().isEmpty()) { fail(R.string.err_no_floor); return; }
        step.setValue(3);
    }

    // Step 3
    public void addCategory(String value) { addUnique(categories, value); }
    /** Returns the category to edit, or null if the input is still in use. */
    public String editCategory(int index, String currentInput) {
        if (!currentInput.trim().isEmpty()) {
            fail(R.string.err_finish_entry);
            return null;
        }
        categoryEditIndex.setValue(index);
        return categories.getValue().get(index);
    }

    public boolean saveCategory(String value) {
        String clean = value.trim();
        if (clean.isEmpty()) return fail(R.string.err_category_name);
        List<String> copy = new ArrayList<>(categories.getValue());
        int index = categoryEditIndex.getValue();
        for (int i = 0; i < copy.size(); i++) {
            if (i != index && copy.get(i).equalsIgnoreCase(clean)) {
                return fail(R.string.err_duplicate_item);
            }
        }
        if (index >= 0) copy.set(index, clean);
        else copy.add(clean);
        categoryEditIndex.setValue(-1);
        categories.setValue(copy);
        return true;
    }

    /** Returns true if the removed category was the one being edited. */
    public boolean removeCategory(int index) {
        int editing = categoryEditIndex.getValue();
        if (index == editing) categoryEditIndex.setValue(-1);
        else if (index < editing) categoryEditIndex.setValue(editing - 1);
        List<String> copy = new ArrayList<>(categories.getValue());
        copy.remove(index);
        categories.setValue(copy);
        return index == editing;
    }

    public void launchSite(String pendingInput) {
        if (Boolean.TRUE.equals(loading.getValue())) return;
        if (!pendingInput.trim().isEmpty() && !saveCategory(pendingInput)) return;
        if (categories.getValue().isEmpty()) { fail(R.string.err_no_category); return; }
        loading.setValue(true);
        Site site = new Site(siteId, name, address, state,
                new ArrayList<>(floors.getValue()), new ArrayList<>(categories.getValue()));
        repository.createSite(site, success -> {
            loading.setValue(false);
            if (success) created.setValue(true);
            else message.setValue(R.string.err_site_save);
        });
    }

    /** Returns false when there is no earlier step, so the screen should close. */
    public boolean previousStep() {
        if (Boolean.TRUE.equals(loading.getValue())) return true;
        if (step.getValue() == 1) return false;
        categoryEditIndex.setValue(-1);
        step.setValue(step.getValue() - 1);
        return true;
    }

    private boolean fail(int resId) { message.setValue(resId); return false; }

    private void addUnique(MutableLiveData<List<String>> data, String value) {
        String clean = value.trim();
        if (clean.isEmpty()) return;
        for (String item : data.getValue()) {
            if (item.equalsIgnoreCase(clean)) { fail(R.string.err_duplicate_item); return; }
        }
        List<String> copy = new ArrayList<>(data.getValue());
        copy.add(clean);
        data.setValue(copy);
    }

    private void remove(MutableLiveData<List<String>> data, String value) {
        List<String> copy = new ArrayList<>(data.getValue());
        copy.remove(value);
        data.setValue(copy);
    }
}
