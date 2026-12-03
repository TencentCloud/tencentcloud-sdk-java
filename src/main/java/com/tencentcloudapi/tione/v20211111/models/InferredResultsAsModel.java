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

public class InferredResultsAsModel extends AbstractModel {

    /**
    * 包含推理结果的评测集名称
    */
    @SerializedName("RelatedDatasetNames")
    @Expose
    private String [] RelatedDatasetNames;

    /**
     * Get 包含推理结果的评测集名称 
     * @return RelatedDatasetNames 包含推理结果的评测集名称
     */
    public String [] getRelatedDatasetNames() {
        return this.RelatedDatasetNames;
    }

    /**
     * Set 包含推理结果的评测集名称
     * @param RelatedDatasetNames 包含推理结果的评测集名称
     */
    public void setRelatedDatasetNames(String [] RelatedDatasetNames) {
        this.RelatedDatasetNames = RelatedDatasetNames;
    }

    public InferredResultsAsModel() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InferredResultsAsModel(InferredResultsAsModel source) {
        if (source.RelatedDatasetNames != null) {
            this.RelatedDatasetNames = new String[source.RelatedDatasetNames.length];
            for (int i = 0; i < source.RelatedDatasetNames.length; i++) {
                this.RelatedDatasetNames[i] = new String(source.RelatedDatasetNames[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "RelatedDatasetNames.", this.RelatedDatasetNames);

    }
}

