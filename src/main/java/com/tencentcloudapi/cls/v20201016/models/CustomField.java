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
package com.tencentcloudapi.cls.v20201016.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CustomField extends AbstractModel {

    /**
    * <p>自定义字段键</p><p>入参限制：不能以“source_”开头；不能为空字符串；长度最多为64</p>
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>自定义字段值</p><p>入参限制：长度最多为128；不能为空字符串</p>
    */
    @SerializedName("Value")
    @Expose
    private String Value;

    /**
     * Get <p>自定义字段键</p><p>入参限制：不能以“source_”开头；不能为空字符串；长度最多为64</p> 
     * @return Key <p>自定义字段键</p><p>入参限制：不能以“source_”开头；不能为空字符串；长度最多为64</p>
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>自定义字段键</p><p>入参限制：不能以“source_”开头；不能为空字符串；长度最多为64</p>
     * @param Key <p>自定义字段键</p><p>入参限制：不能以“source_”开头；不能为空字符串；长度最多为64</p>
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>自定义字段值</p><p>入参限制：长度最多为128；不能为空字符串</p> 
     * @return Value <p>自定义字段值</p><p>入参限制：长度最多为128；不能为空字符串</p>
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set <p>自定义字段值</p><p>入参限制：长度最多为128；不能为空字符串</p>
     * @param Value <p>自定义字段值</p><p>入参限制：长度最多为128；不能为空字符串</p>
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    public CustomField() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomField(CustomField source) {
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

