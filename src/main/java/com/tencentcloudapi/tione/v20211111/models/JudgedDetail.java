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

public class JudgedDetail extends AbstractModel {

    /**
    * 待评测模型的输入，JSON字符串。例如：
```json
{
      "messages":[
           {"role":"system","content":"xxx"},
           {"role":"user","content":"1+1=?"},
           {"role":"assistant","content":"2"},
           {"role":"user","content":"1+2=?"},
           {"role":"assistant","content":"3"}],
      "seed":123
}
```
    */
    @SerializedName("Request")
    @Expose
    private String Request;

    /**
    * 裁判模型打分详情
    */
    @SerializedName("PipelineDetailedResults")
    @Expose
    private PipelineDetailedResults PipelineDetailedResults;

    /**
    * 待评测模型的回答，JSON字符串列表
    */
    @SerializedName("Responses")
    @Expose
    private String [] Responses;

    /**
     * Get 待评测模型的输入，JSON字符串。例如：
```json
{
      "messages":[
           {"role":"system","content":"xxx"},
           {"role":"user","content":"1+1=?"},
           {"role":"assistant","content":"2"},
           {"role":"user","content":"1+2=?"},
           {"role":"assistant","content":"3"}],
      "seed":123
}
``` 
     * @return Request 待评测模型的输入，JSON字符串。例如：
```json
{
      "messages":[
           {"role":"system","content":"xxx"},
           {"role":"user","content":"1+1=?"},
           {"role":"assistant","content":"2"},
           {"role":"user","content":"1+2=?"},
           {"role":"assistant","content":"3"}],
      "seed":123
}
```
     */
    public String getRequest() {
        return this.Request;
    }

    /**
     * Set 待评测模型的输入，JSON字符串。例如：
```json
{
      "messages":[
           {"role":"system","content":"xxx"},
           {"role":"user","content":"1+1=?"},
           {"role":"assistant","content":"2"},
           {"role":"user","content":"1+2=?"},
           {"role":"assistant","content":"3"}],
      "seed":123
}
```
     * @param Request 待评测模型的输入，JSON字符串。例如：
```json
{
      "messages":[
           {"role":"system","content":"xxx"},
           {"role":"user","content":"1+1=?"},
           {"role":"assistant","content":"2"},
           {"role":"user","content":"1+2=?"},
           {"role":"assistant","content":"3"}],
      "seed":123
}
```
     */
    public void setRequest(String Request) {
        this.Request = Request;
    }

    /**
     * Get 裁判模型打分详情 
     * @return PipelineDetailedResults 裁判模型打分详情
     */
    public PipelineDetailedResults getPipelineDetailedResults() {
        return this.PipelineDetailedResults;
    }

    /**
     * Set 裁判模型打分详情
     * @param PipelineDetailedResults 裁判模型打分详情
     */
    public void setPipelineDetailedResults(PipelineDetailedResults PipelineDetailedResults) {
        this.PipelineDetailedResults = PipelineDetailedResults;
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

    public JudgedDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public JudgedDetail(JudgedDetail source) {
        if (source.Request != null) {
            this.Request = new String(source.Request);
        }
        if (source.PipelineDetailedResults != null) {
            this.PipelineDetailedResults = new PipelineDetailedResults(source.PipelineDetailedResults);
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
        this.setParamSimple(map, prefix + "Request", this.Request);
        this.setParamObj(map, prefix + "PipelineDetailedResults.", this.PipelineDetailedResults);
        this.setParamArraySimple(map, prefix + "Responses.", this.Responses);

    }
}

