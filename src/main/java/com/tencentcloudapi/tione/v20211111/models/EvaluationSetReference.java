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

public class EvaluationSetReference extends AbstractModel {

    /**
    * 评测项ID
    */
    @SerializedName("EvaluationSetId")
    @Expose
    private String EvaluationSetId;

    /**
    * 针对评测项进行了修改的部分
    */
    @SerializedName("Dataset")
    @Expose
    private SimpleCFSConfig Dataset;

    /**
    * 评测项来源
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
     * Get 评测项ID 
     * @return EvaluationSetId 评测项ID
     */
    public String getEvaluationSetId() {
        return this.EvaluationSetId;
    }

    /**
     * Set 评测项ID
     * @param EvaluationSetId 评测项ID
     */
    public void setEvaluationSetId(String EvaluationSetId) {
        this.EvaluationSetId = EvaluationSetId;
    }

    /**
     * Get 针对评测项进行了修改的部分 
     * @return Dataset 针对评测项进行了修改的部分
     */
    public SimpleCFSConfig getDataset() {
        return this.Dataset;
    }

    /**
     * Set 针对评测项进行了修改的部分
     * @param Dataset 针对评测项进行了修改的部分
     */
    public void setDataset(SimpleCFSConfig Dataset) {
        this.Dataset = Dataset;
    }

    /**
     * Get 评测项来源 
     * @return Source 评测项来源
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set 评测项来源
     * @param Source 评测项来源
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    public EvaluationSetReference() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationSetReference(EvaluationSetReference source) {
        if (source.EvaluationSetId != null) {
            this.EvaluationSetId = new String(source.EvaluationSetId);
        }
        if (source.Dataset != null) {
            this.Dataset = new SimpleCFSConfig(source.Dataset);
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EvaluationSetId", this.EvaluationSetId);
        this.setParamObj(map, prefix + "Dataset.", this.Dataset);
        this.setParamSimple(map, prefix + "Source", this.Source);

    }
}

