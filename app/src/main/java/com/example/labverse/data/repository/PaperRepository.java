package com.example.labverse.data.repository;

import com.example.labverse.data.model.Paper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PaperRepository {

    public List<Paper> getPapers() {
        List<Paper> list = new ArrayList<>();
        list.add(new Paper(
                "Advancements in Quantum Computing",
                Arrays.asList("Smith, J.", "et al."),
                "Nature, 2023",
                "10.1000/xyz123",
                Arrays.asList("quantum", "computing"),
                67,
                "High",
                null,
                ""));
        list.add(new Paper(
                "The Future of Artificial Intelligence",
                Arrays.asList("Johnson, A.", "et al."),
                "Science, 2022",
                "10.1000/abc987",
                Arrays.asList("ai"),
                100,
                "Med",
                null,
                ""));
        list.add(new Paper(
                "Breakthroughs in Genetic Engineering",
                Arrays.asList("Williams, L.", "et al."),
                "Cell, 2024",
                "10.1000/def456",
                Arrays.asList("genetics"),
                0,
                "Low",
                null,
                ""));
        return list;
    }
}


