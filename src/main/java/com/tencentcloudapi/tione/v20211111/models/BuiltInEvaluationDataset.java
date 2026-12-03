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

public class BuiltInEvaluationDataset extends AbstractModel {

    /**
    * 内置评测集 ID
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * 内置评测集名称
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 内置评测集简介
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * 内置评测集样例
    */
    @SerializedName("Samples")
    @Expose
    private BuiltInEvaluationDatasetItem [] Samples;

    /**
    * 评测指标简介
    */
    @SerializedName("MetricIntros")
    @Expose
    private MetricIntro [] MetricIntros;

    /**
     * Get 内置评测集 ID 
     * @return Id 内置评测集 ID
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set 内置评测集 ID
     * @param Id 内置评测集 ID
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get 内置评测集名称 
     * @return Name 内置评测集名称
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 内置评测集名称
     * @param Name 内置评测集名称
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 内置评测集简介 
     * @return Description 内置评测集简介
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set 内置评测集简介
     * @param Description 内置评测集简介
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get 内置评测集样例 
     * @return Samples 内置评测集样例
     */
    public BuiltInEvaluationDatasetItem [] getSamples() {
        return this.Samples;
    }

    /**
     * Set 内置评测集样例
     * @param Samples 内置评测集样例
     */
    public void setSamples(BuiltInEvaluationDatasetItem [] Samples) {
        this.Samples = Samples;
    }

    /**
     * Get 评测指标简介 
     * @return MetricIntros 评测指标简介
     */
    public MetricIntro [] getMetricIntros() {
        return this.MetricIntros;
    }

    /**
     * Set 评测指标简介
     * @param MetricIntros 评测指标简介
     */
    public void setMetricIntros(MetricIntro [] MetricIntros) {
        this.MetricIntros = MetricIntros;
    }

    public BuiltInEvaluationDataset() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BuiltInEvaluationDataset(BuiltInEvaluationDataset source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Samples != null) {
            this.Samples = new BuiltInEvaluationDatasetItem[source.Samples.length];
            for (int i = 0; i < source.Samples.length; i++) {
                this.Samples[i] = new BuiltInEvaluationDatasetItem(source.Samples[i]);
            }
        }
        if (source.MetricIntros != null) {
            this.MetricIntros = new MetricIntro[source.MetricIntros.length];
            for (int i = 0; i < source.MetricIntros.length; i++) {
                this.MetricIntros[i] = new MetricIntro(source.MetricIntros[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArrayObj(map, prefix + "Samples.", this.Samples);
        this.setParamArrayObj(map, prefix + "MetricIntros.", this.MetricIntros);

    }
}

