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
package com.tencentcloudapi.ocr.v20181119.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class Choice extends AbstractModel {

    /**
    * <p>结果序号，从 0 开始。</p>
    */
    @SerializedName("Index")
    @Expose
    private Long Index;

    /**
    * <p>结束原因，正常完成时为 stop。</p>
    */
    @SerializedName("FinishReason")
    @Expose
    private String FinishReason;

    /**
    * <p>完整结果消息，同步模式返回。Content 字段为 OCRContent 的 JSON 字符串，客户端需要再做一次 JSON 反序列化。</p>
    */
    @SerializedName("Message")
    @Expose
    private ChoiceMessage Message;

    /**
     * Get <p>结果序号，从 0 开始。</p> 
     * @return Index <p>结果序号，从 0 开始。</p>
     */
    public Long getIndex() {
        return this.Index;
    }

    /**
     * Set <p>结果序号，从 0 开始。</p>
     * @param Index <p>结果序号，从 0 开始。</p>
     */
    public void setIndex(Long Index) {
        this.Index = Index;
    }

    /**
     * Get <p>结束原因，正常完成时为 stop。</p> 
     * @return FinishReason <p>结束原因，正常完成时为 stop。</p>
     */
    public String getFinishReason() {
        return this.FinishReason;
    }

    /**
     * Set <p>结束原因，正常完成时为 stop。</p>
     * @param FinishReason <p>结束原因，正常完成时为 stop。</p>
     */
    public void setFinishReason(String FinishReason) {
        this.FinishReason = FinishReason;
    }

    /**
     * Get <p>完整结果消息，同步模式返回。Content 字段为 OCRContent 的 JSON 字符串，客户端需要再做一次 JSON 反序列化。</p> 
     * @return Message <p>完整结果消息，同步模式返回。Content 字段为 OCRContent 的 JSON 字符串，客户端需要再做一次 JSON 反序列化。</p>
     */
    public ChoiceMessage getMessage() {
        return this.Message;
    }

    /**
     * Set <p>完整结果消息，同步模式返回。Content 字段为 OCRContent 的 JSON 字符串，客户端需要再做一次 JSON 反序列化。</p>
     * @param Message <p>完整结果消息，同步模式返回。Content 字段为 OCRContent 的 JSON 字符串，客户端需要再做一次 JSON 反序列化。</p>
     */
    public void setMessage(ChoiceMessage Message) {
        this.Message = Message;
    }

    public Choice() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Choice(Choice source) {
        if (source.Index != null) {
            this.Index = new Long(source.Index);
        }
        if (source.FinishReason != null) {
            this.FinishReason = new String(source.FinishReason);
        }
        if (source.Message != null) {
            this.Message = new ChoiceMessage(source.Message);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Index", this.Index);
        this.setParamSimple(map, prefix + "FinishReason", this.FinishReason);
        this.setParamObj(map, prefix + "Message.", this.Message);

    }
}

