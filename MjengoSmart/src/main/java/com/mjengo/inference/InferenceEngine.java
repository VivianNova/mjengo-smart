package com.mjengo.inference;

import com.mjengo.facts.FactBase;

public interface InferenceEngine {

    FactBase run(FactBase factBase);

    boolean isComplete(FactBase factBase);

    int getRulesFiredCount();

    void reset();
}