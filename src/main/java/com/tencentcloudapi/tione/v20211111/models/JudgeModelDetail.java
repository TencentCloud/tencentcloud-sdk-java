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

public class JudgeModelDetail extends AbstractModel {

    /**
    * Prompt输入
    */
    @SerializedName("Prompt")
    @Expose
    private String Prompt;

    /**
    * 对应需求单区域3节点1的“模型评价”
    */
    @SerializedName("Response")
    @Expose
    private String Response;

    /**
    * 错误信息
    */
    @SerializedName("Error")
    @Expose
    private String Error;

    /**
    * 裁判模型名称
    */
    @SerializedName("JudgeName")
    @Expose
    private String JudgeName;

    /**
     * Get Prompt输入 
     * @return Prompt Prompt输入
     */
    public String getPrompt() {
        return this.Prompt;
    }

    /**
     * Set Prompt输入
     * @param Prompt Prompt输入
     */
    public void setPrompt(String Prompt) {
        this.Prompt = Prompt;
    }

    /**
     * Get 对应需求单区域3节点1的“模型评价” 
     * @return Response 对应需求单区域3节点1的“模型评价”
     */
    public String getResponse() {
        return this.Response;
    }

    /**
     * Set 对应需求单区域3节点1的“模型评价”
     * @param Response 对应需求单区域3节点1的“模型评价”
     */
    public void setResponse(String Response) {
        this.Response = Response;
    }

    /**
     * Get 错误信息 
     * @return Error 错误信息
     */
    public String getError() {
        return this.Error;
    }

    /**
     * Set 错误信息
     * @param Error 错误信息
     */
    public void setError(String Error) {
        this.Error = Error;
    }

    /**
     * Get 裁判模型名称 
     * @return JudgeName 裁判模型名称
     */
    public String getJudgeName() {
        return this.JudgeName;
    }

    /**
     * Set 裁判模型名称
     * @param JudgeName 裁判模型名称
     */
    public void setJudgeName(String JudgeName) {
        this.JudgeName = JudgeName;
    }

    public JudgeModelDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public JudgeModelDetail(JudgeModelDetail source) {
        if (source.Prompt != null) {
            this.Prompt = new String(source.Prompt);
        }
        if (source.Response != null) {
            this.Response = new String(source.Response);
        }
        if (source.Error != null) {
            this.Error = new String(source.Error);
        }
        if (source.JudgeName != null) {
            this.JudgeName = new String(source.JudgeName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Prompt", this.Prompt);
        this.setParamSimple(map, prefix + "Response", this.Response);
        this.setParamSimple(map, prefix + "Error", this.Error);
        this.setParamSimple(map, prefix + "JudgeName", this.JudgeName);

    }
}

