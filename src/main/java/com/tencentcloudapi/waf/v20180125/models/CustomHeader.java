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
package com.tencentcloudapi.waf.v20180125.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CustomHeader extends AbstractModel {

    /**
    * 自定义头部Key信息
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * 自定义头部Value信息
    */
    @SerializedName("Value")
    @Expose
    private String Value;

    /**
    * 自定义头部类型：default: 内置; custom: 自定义
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
     * Get 自定义头部Key信息 
     * @return Key 自定义头部Key信息
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set 自定义头部Key信息
     * @param Key 自定义头部Key信息
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get 自定义头部Value信息 
     * @return Value 自定义头部Value信息
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set 自定义头部Value信息
     * @param Value 自定义头部Value信息
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    /**
     * Get 自定义头部类型：default: 内置; custom: 自定义 
     * @return Type 自定义头部类型：default: 内置; custom: 自定义
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set 自定义头部类型：default: 内置; custom: 自定义
     * @param Type 自定义头部类型：default: 内置; custom: 自定义
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    public CustomHeader() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomHeader(CustomHeader source) {
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Value != null) {
            this.Value = new String(source.Value);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "Type", this.Type);

    }
}

