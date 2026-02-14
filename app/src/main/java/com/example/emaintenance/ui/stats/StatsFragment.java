package com.example.emaintenance.ui.stats;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.example.emaintenance.R;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;
import java.util.List;


public class StatsFragment extends Fragment {

    PieChart piechart;

    BarChart barChart;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_stats, container, false);
        piechart = view.findViewById(R.id.piechart);

        ArrayList<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(10, "Open"));
        entries.add(new PieEntry(20, "Close"));
        entries.add(new PieEntry(30, "In Process"));
        entries.add(new PieEntry(45, "Future"));

        PieDataSet pieDataSet = new PieDataSet(entries, "Status");
        pieDataSet.setColors(ColorTemplate.COLORFUL_COLORS);
        pieDataSet.setValueTextColor(R.color.backgroundCard);
        pieDataSet.setValueTextSize(22f);
        pieDataSet.setSliceSpace(2f);


        PieChart pieChart = view.findViewById(R.id.piechart);
        pieChart.setData(new PieData(pieDataSet));
        pieChart.getDescription().setEnabled(false);
        pieChart.animateY(1000);
        pieChart.getLegend().setEnabled(false);
        pieChart.setDrawHoleEnabled(false);
        pieChart.setUsePercentValues(true);


        barChart = view.findViewById(R.id.barChart);
        String[] categories = {"Electrical", "Plumbing", "Carpenter", "HVAC"};

        // Entries for each status (x = group index)
        List<BarEntry> open = new ArrayList<>();
        List<BarEntry> closed = new ArrayList<>();
        List<BarEntry> inProcess = new ArrayList<>();
        List<BarEntry> future = new ArrayList<>();

        open.add(new BarEntry(0, 10));
        closed.add(new BarEntry(0, 20));
        inProcess.add(new BarEntry(0, 15));
        future.add(new BarEntry(0, 5));

        open.add(new BarEntry(1, 12));
        closed.add(new BarEntry(1, 18));
        inProcess.add(new BarEntry(1, 10));
        future.add(new BarEntry(1, 8));

        open.add(new BarEntry(2, 5));
        closed.add(new BarEntry(2, 25));
        inProcess.add(new BarEntry(2, 20));
        future.add(new BarEntry(2, 12));

        open.add(new BarEntry(3, 20));
        closed.add(new BarEntry(3, 15));
        inProcess.add(new BarEntry(3, 10));
        future.add(new BarEntry(3, 10));

        //DataSets
        BarDataSet setOpen = new BarDataSet(open, "Open");
        setOpen.setColor(Color.BLUE);

        BarDataSet setClosed = new BarDataSet(closed, "Closed");
        setClosed.setColor(Color.RED);

        BarDataSet setInProcess = new BarDataSet(inProcess, "In Process");
        setInProcess.setColor(Color.YELLOW);

        BarDataSet setFuture = new BarDataSet(future, "Future");
        setFuture.setColor(Color.GREEN);

        //Prepare and Group the Data
        BarData data = new BarData(setOpen, setClosed, setInProcess, setFuture);
        float barWidth = 0.18f; // width of each bar
        float groupSpace = 0.3f;
        float barSpace = 0.02f;

        data.setBarWidth(barWidth); // Important
        barChart.setData(data);

        // Group bars by category (x = groupIndex)
        barChart.groupBars(0f, groupSpace, barSpace);
        barChart.invalidate();
        barChart.animateY(1000);
        barChart.getAxisLeft().setEnabled(false);
        barChart.getAxisRight().setEnabled(false);
        barChart.setExtraBottomOffset(20f);
        barChart.getDescription().setEnabled(false);
        barChart.getLegend().setEnabled(true);
        barChart.setDragEnabled(true);
        barChart.setVisibleXRangeMaximum(3);

        //X-Axis Setup
        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(categories));
        xAxis.setGranularity(1f);
        xAxis.setCenterAxisLabels(true);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        //xAxis.setAxisMaximum(categories.length); // 4
        xAxis.setDrawGridLines(false);

        float groupWidth = barChart.getBarData().getGroupWidth(groupSpace, barSpace);
        xAxis.setAxisMinimum(0f);
        xAxis.setAxisMaximum(0f + 0f + groupWidth * categories.length);

        barChart.groupBars(0f, groupSpace, barSpace);
        barChart.invalidate();

        //Add and Remove Legends
        Legend legend = barChart.getLegend();
        legend.setVerticalAlignment(Legend.LegendVerticalAlignment.BOTTOM);
        legend.setHorizontalAlignment(Legend.LegendHorizontalAlignment.CENTER);
        legend.setOrientation(Legend.LegendOrientation.HORIZONTAL);
        legend.setDrawInside(false); // Draw legend outside chart area


        return view;

    }

}