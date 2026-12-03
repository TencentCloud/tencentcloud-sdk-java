/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class EvaluationDatasetCategoryEntry extends AbstractModel {

    /**
    * 评测集类别
    */
    @SerializedName("Category")
    @Expose
    private String Category;

    /**
    * 内置客观评测集
    */
    @SerializedName("ObjectiveDatasets")
    @Expose
    private BuiltInEvaluationDataset [] ObjectiveDatasets;

    /**
    * 子类别
    */
    @SerializedName("Entries")
    @Expose
    private EvaluationDatasetCategoryEntry [] Entries;

    /**
     * Get 评测集类别 
     * @return Category 评测集类别
     */
    public String getCategory() {
        return this.Category;
    }

    /**
     * Set 评测集类别
     * @param Category 评测集类别
     */
    public void setCategory(String Category) {
        this.Category = Category;
    }

    /**
     * Get 内置客观评测集 
     * @return ObjectiveDatasets 内置客观评测集
     */
    public BuiltInEvaluationDataset [] getObjectiveDatasets() {
        return this.ObjectiveDatasets;
    }

    /**
     * Set 内置客观评测集
     * @param ObjectiveDatasets 内置客观评测集
     */
    public void setObjectiveDatasets(BuiltInEvaluationDataset [] ObjectiveDatasets) {
        this.ObjectiveDatasets = ObjectiveDatasets;
    }

    /**
     * Get 子类别 
     * @return Entries 子类别
     */
    public EvaluationDatasetCategoryEntry [] getEntries() {
        return this.Entries;
    }

    /**
     * Set 子类别
     * @param Entries 子类别
     */
    public void setEntries(EvaluationDatasetCategoryEntry [] Entries) {
        this.Entries = Entries;
    }

    public EvaluationDatasetCategoryEntry() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationDatasetCategoryEntry(EvaluationDatasetCategoryEntry source) {
        if (source.Category != null) {
            this.Category = new String(source.Category);
        }
        if (source.ObjectiveDatasets != null) {
            this.ObjectiveDatasets = new BuiltInEvaluationDataset[source.ObjectiveDatasets.length];
            for (int i = 0; i < source.ObjectiveDatasets.length; i++) {
                this.ObjectiveDatasets[i] = new BuiltInEvaluationDataset(source.ObjectiveDatasets[i]);
            }
        }
        if (source.Entries != null) {
            this.Entries = new EvaluationDatasetCategoryEntry[source.Entries.length];
            for (int i = 0; i < source.Entries.length; i++) {
                this.Entries[i] = new EvaluationDatasetCategoryEntry(source.Entries[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Category", this.Category);
        this.setParamArrayObj(map, prefix + "ObjectiveDatasets.", this.ObjectiveDatasets);
        this.setParamArrayObj(map, prefix + "Entries.", this.Entries);

    }
}

