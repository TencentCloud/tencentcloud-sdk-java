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
package com.tencentcloudapi.mps.v20190612.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class WhiteModelUsage extends AbstractModel {

    /**
    * <p>上下文输入累计</p>
    */
    @SerializedName("InputTokens")
    @Expose
    private Long InputTokens;

    /**
    * <p>原始输入里命中缓存的部分（input_tokens 的子集）</p>
    */
    @SerializedName("CachedReadTokens")
    @Expose
    private Long CachedReadTokens;

    /**
    * <p>新写入缓存的部分（input_tokens 的子集）</p>
    */
    @SerializedName("CacheWriteTokens")
    @Expose
    private Long CacheWriteTokens;

    /**
    * <p>模型输出累计</p>
    */
    @SerializedName("OutputTokens")
    @Expose
    private Long OutputTokens;

    /**
    * <p>总的上下文累计</p>
    */
    @SerializedName("TotalTokens")
    @Expose
    private Long TotalTokens;

    /**
     * Get <p>上下文输入累计</p> 
     * @return InputTokens <p>上下文输入累计</p>
     */
    public Long getInputTokens() {
        return this.InputTokens;
    }

    /**
     * Set <p>上下文输入累计</p>
     * @param InputTokens <p>上下文输入累计</p>
     */
    public void setInputTokens(Long InputTokens) {
        this.InputTokens = InputTokens;
    }

    /**
     * Get <p>原始输入里命中缓存的部分（input_tokens 的子集）</p> 
     * @return CachedReadTokens <p>原始输入里命中缓存的部分（input_tokens 的子集）</p>
     */
    public Long getCachedReadTokens() {
        return this.CachedReadTokens;
    }

    /**
     * Set <p>原始输入里命中缓存的部分（input_tokens 的子集）</p>
     * @param CachedReadTokens <p>原始输入里命中缓存的部分（input_tokens 的子集）</p>
     */
    public void setCachedReadTokens(Long CachedReadTokens) {
        this.CachedReadTokens = CachedReadTokens;
    }

    /**
     * Get <p>新写入缓存的部分（input_tokens 的子集）</p> 
     * @return CacheWriteTokens <p>新写入缓存的部分（input_tokens 的子集）</p>
     */
    public Long getCacheWriteTokens() {
        return this.CacheWriteTokens;
    }

    /**
     * Set <p>新写入缓存的部分（input_tokens 的子集）</p>
     * @param CacheWriteTokens <p>新写入缓存的部分（input_tokens 的子集）</p>
     */
    public void setCacheWriteTokens(Long CacheWriteTokens) {
        this.CacheWriteTokens = CacheWriteTokens;
    }

    /**
     * Get <p>模型输出累计</p> 
     * @return OutputTokens <p>模型输出累计</p>
     */
    public Long getOutputTokens() {
        return this.OutputTokens;
    }

    /**
     * Set <p>模型输出累计</p>
     * @param OutputTokens <p>模型输出累计</p>
     */
    public void setOutputTokens(Long OutputTokens) {
        this.OutputTokens = OutputTokens;
    }

    /**
     * Get <p>总的上下文累计</p> 
     * @return TotalTokens <p>总的上下文累计</p>
     */
    public Long getTotalTokens() {
        return this.TotalTokens;
    }

    /**
     * Set <p>总的上下文累计</p>
     * @param TotalTokens <p>总的上下文累计</p>
     */
    public void setTotalTokens(Long TotalTokens) {
        this.TotalTokens = TotalTokens;
    }

    public WhiteModelUsage() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WhiteModelUsage(WhiteModelUsage source) {
        if (source.InputTokens != null) {
            this.InputTokens = new Long(source.InputTokens);
        }
        if (source.CachedReadTokens != null) {
            this.CachedReadTokens = new Long(source.CachedReadTokens);
        }
        if (source.CacheWriteTokens != null) {
            this.CacheWriteTokens = new Long(source.CacheWriteTokens);
        }
        if (source.OutputTokens != null) {
            this.OutputTokens = new Long(source.OutputTokens);
        }
        if (source.TotalTokens != null) {
            this.TotalTokens = new Long(source.TotalTokens);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InputTokens", this.InputTokens);
        this.setParamSimple(map, prefix + "CachedReadTokens", this.CachedReadTokens);
        this.setParamSimple(map, prefix + "CacheWriteTokens", this.CacheWriteTokens);
        this.setParamSimple(map, prefix + "OutputTokens", this.OutputTokens);
        this.setParamSimple(map, prefix + "TotalTokens", this.TotalTokens);

    }
}

