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

public class Usage extends AbstractModel {

    /**
    * <p>输入 Token 数，包含文本 Token 与图像视觉 Token。</p>
    */
    @SerializedName("PromptTokens")
    @Expose
    private Long PromptTokens;

    /**
    * <p>输出 Token 数，按 OCR 结果 JSON 字符串计算。</p>
    */
    @SerializedName("CompletionTokens")
    @Expose
    private Long CompletionTokens;

    /**
    * <p>总 Token 数 = PromptTokens + CompletionTokens，作为计费口径。</p>
    */
    @SerializedName("TotalTokens")
    @Expose
    private Long TotalTokens;

    /**
     * Get <p>输入 Token 数，包含文本 Token 与图像视觉 Token。</p> 
     * @return PromptTokens <p>输入 Token 数，包含文本 Token 与图像视觉 Token。</p>
     */
    public Long getPromptTokens() {
        return this.PromptTokens;
    }

    /**
     * Set <p>输入 Token 数，包含文本 Token 与图像视觉 Token。</p>
     * @param PromptTokens <p>输入 Token 数，包含文本 Token 与图像视觉 Token。</p>
     */
    public void setPromptTokens(Long PromptTokens) {
        this.PromptTokens = PromptTokens;
    }

    /**
     * Get <p>输出 Token 数，按 OCR 结果 JSON 字符串计算。</p> 
     * @return CompletionTokens <p>输出 Token 数，按 OCR 结果 JSON 字符串计算。</p>
     */
    public Long getCompletionTokens() {
        return this.CompletionTokens;
    }

    /**
     * Set <p>输出 Token 数，按 OCR 结果 JSON 字符串计算。</p>
     * @param CompletionTokens <p>输出 Token 数，按 OCR 结果 JSON 字符串计算。</p>
     */
    public void setCompletionTokens(Long CompletionTokens) {
        this.CompletionTokens = CompletionTokens;
    }

    /**
     * Get <p>总 Token 数 = PromptTokens + CompletionTokens，作为计费口径。</p> 
     * @return TotalTokens <p>总 Token 数 = PromptTokens + CompletionTokens，作为计费口径。</p>
     */
    public Long getTotalTokens() {
        return this.TotalTokens;
    }

    /**
     * Set <p>总 Token 数 = PromptTokens + CompletionTokens，作为计费口径。</p>
     * @param TotalTokens <p>总 Token 数 = PromptTokens + CompletionTokens，作为计费口径。</p>
     */
    public void setTotalTokens(Long TotalTokens) {
        this.TotalTokens = TotalTokens;
    }

    public Usage() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Usage(Usage source) {
        if (source.PromptTokens != null) {
            this.PromptTokens = new Long(source.PromptTokens);
        }
        if (source.CompletionTokens != null) {
            this.CompletionTokens = new Long(source.CompletionTokens);
        }
        if (source.TotalTokens != null) {
            this.TotalTokens = new Long(source.TotalTokens);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PromptTokens", this.PromptTokens);
        this.setParamSimple(map, prefix + "CompletionTokens", this.CompletionTokens);
        this.setParamSimple(map, prefix + "TotalTokens", this.TotalTokens);

    }
}

