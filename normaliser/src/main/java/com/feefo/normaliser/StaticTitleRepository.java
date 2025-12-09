package com.feefo.normaliser;

import java.util.List;

public class StaticTitleRepository implements TitleRepository {
    @Override
    public List<String> getTitles(){
        return List.of(
                "Architect",
                "Software engineer",
                "Quantity surveyor",
                "Accountant"
        );
    }
}