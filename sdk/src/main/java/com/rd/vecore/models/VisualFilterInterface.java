package com.rd.vecore.models;

import com.rd.vecore.exception.InvalidArgumentException;
import java.util.List;

public interface VisualFilterInterface {
    void changeFilterList(List<VisualFilterConfig> var1) throws InvalidArgumentException;

    void changeFilter(int var1, float... var2) throws InvalidArgumentException;

    void changeFilter(VisualFilterConfig var1) throws InvalidArgumentException;

    List<VisualFilterConfig> getFilterList();
}
