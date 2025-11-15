package com.example.nguyenluongbin_bt;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class FragmentTwo extends Fragment {

    private RecyclerView recyclerView;
    private RecyclerViewAdapter adapter;
    private ArrayList<Item> data;

    public FragmentTwo() { }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_two, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        data = new ArrayList<>();
        data.add(new Item("Sản phẩm 1", "Mô tả sản phẩm 1, Mẫu mã hiện đại."));
        data.add(new Item("Sản phẩm 2", "Mô tả sản phẩm 2, Bền đẹp."));
        data.add(new Item("Sản phẩm 3", "Mô tả sản phẩm 3, Cháy hàng."));
        data.add(new Item("Sản phẩm 4", "Mô tả sản phẩm 4, Giảm giá sâu."));
        data.add(new Item("Sản phẩm 4", "Mô tả sản phẩm 5, Mẫu mới nhất."));

        adapter = new RecyclerViewAdapter(data);
        recyclerView.setAdapter(adapter);

        return view;
    }
}
