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

public class DatasetWithResults extends AbstractModel {

    /**
    * 评测集路径信息
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatasetCFSConfig")
    @Expose
    private SimpleCFSConfig DatasetCFSConfig;

    /**
    * 评测输出配置
    */
    @SerializedName("Outputs")
    @Expose
    private EvaluationOutput [] Outputs;

    /**
     * Get 评测集路径信息
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatasetCFSConfig 评测集路径信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SimpleCFSConfig getDatasetCFSConfig() {
        return this.DatasetCFSConfig;
    }

    /**
     * Set 评测集路径信息
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatasetCFSConfig 评测集路径信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatasetCFSConfig(SimpleCFSConfig DatasetCFSConfig) {
        this.DatasetCFSConfig = DatasetCFSConfig;
    }

    /**
     * Get 评测输出配置 
     * @return Outputs 评测输出配置
     */
    public EvaluationOutput [] getOutputs() {
        return this.Outputs;
    }

    /**
     * Set 评测输出配置
     * @param Outputs 评测输出配置
     */
    public void setOutputs(EvaluationOutput [] Outputs) {
        this.Outputs = Outputs;
    }

    public DatasetWithResults() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DatasetWithResults(DatasetWithResults source) {
        if (source.DatasetCFSConfig != null) {
            this.DatasetCFSConfig = new SimpleCFSConfig(source.DatasetCFSConfig);
        }
        if (source.Outputs != null) {
            this.Outputs = new EvaluationOutput[source.Outputs.length];
            for (int i = 0; i < source.Outputs.length; i++) {
                this.Outputs[i] = new EvaluationOutput(source.Outputs[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "DatasetCFSConfig.", this.DatasetCFSConfig);
        this.setParamArrayObj(map, prefix + "Outputs.", this.Outputs);

    }
}

