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

public class ScoringInput extends AbstractModel {

    /**
    * 数据集的一条输入
    */
    @SerializedName("Data")
    @Expose
    private String Data;

    /**
    * 该数据的推理结果
    */
    @SerializedName("Responses")
    @Expose
    private String [] Responses;

    /**
     * Get 数据集的一条输入 
     * @return Data 数据集的一条输入
     */
    public String getData() {
        return this.Data;
    }

    /**
     * Set 数据集的一条输入
     * @param Data 数据集的一条输入
     */
    public void setData(String Data) {
        this.Data = Data;
    }

    /**
     * Get 该数据的推理结果 
     * @return Responses 该数据的推理结果
     */
    public String [] getResponses() {
        return this.Responses;
    }

    /**
     * Set 该数据的推理结果
     * @param Responses 该数据的推理结果
     */
    public void setResponses(String [] Responses) {
        this.Responses = Responses;
    }

    public ScoringInput() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ScoringInput(ScoringInput source) {
        if (source.Data != null) {
            this.Data = new String(source.Data);
        }
        if (source.Responses != null) {
            this.Responses = new String[source.Responses.length];
            for (int i = 0; i < source.Responses.length; i++) {
                this.Responses[i] = new String(source.Responses[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Data", this.Data);
        this.setParamArraySimple(map, prefix + "Responses.", this.Responses);

    }
}

