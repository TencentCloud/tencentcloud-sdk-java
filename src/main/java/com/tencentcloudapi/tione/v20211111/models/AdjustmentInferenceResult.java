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

public class AdjustmentInferenceResult extends AbstractModel {

    /**
    * 推理状态
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * 推理错误信息
    */
    @SerializedName("Error")
    @Expose
    private String Error;

    /**
    * 待评测模型的回答，JSON字符串列表
    */
    @SerializedName("Responses")
    @Expose
    private String [] Responses;

    /**
     * Get 推理状态 
     * @return Status 推理状态
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set 推理状态
     * @param Status 推理状态
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get 推理错误信息 
     * @return Error 推理错误信息
     */
    public String getError() {
        return this.Error;
    }

    /**
     * Set 推理错误信息
     * @param Error 推理错误信息
     */
    public void setError(String Error) {
        this.Error = Error;
    }

    /**
     * Get 待评测模型的回答，JSON字符串列表 
     * @return Responses 待评测模型的回答，JSON字符串列表
     */
    public String [] getResponses() {
        return this.Responses;
    }

    /**
     * Set 待评测模型的回答，JSON字符串列表
     * @param Responses 待评测模型的回答，JSON字符串列表
     */
    public void setResponses(String [] Responses) {
        this.Responses = Responses;
    }

    public AdjustmentInferenceResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AdjustmentInferenceResult(AdjustmentInferenceResult source) {
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Error != null) {
            this.Error = new String(source.Error);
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
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Error", this.Error);
        this.setParamArraySimple(map, prefix + "Responses.", this.Responses);

    }
}

