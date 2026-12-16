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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ExperimentTag extends AbstractModel {

    /**
    * 标签键（调用方自定义，系统保留 key 会被忽略）
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * 标签值（调用方自定义）
    */
    @SerializedName("Value")
    @Expose
    private String Value;

    /**
     * Get 标签键（调用方自定义，系统保留 key 会被忽略） 
     * @return Key 标签键（调用方自定义，系统保留 key 会被忽略）
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set 标签键（调用方自定义，系统保留 key 会被忽略）
     * @param Key 标签键（调用方自定义，系统保留 key 会被忽略）
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get 标签值（调用方自定义） 
     * @return Value 标签值（调用方自定义）
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set 标签值（调用方自定义）
     * @param Value 标签值（调用方自定义）
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    public ExperimentTag() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExperimentTag(ExperimentTag source) {
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Value != null) {
            this.Value = new String(source.Value);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Value", this.Value);

    }
}

