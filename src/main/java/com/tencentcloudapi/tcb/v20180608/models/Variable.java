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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class Variable extends AbstractModel {

    /**
    * <p>变量的名称</p>
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>变量的值</p>
    */
    @SerializedName("Value")
    @Expose
    private String Value;

    /**
    * <p>环境变量引用来源，用于通过 FieldRef 引用环境级 Secret。仅 CBF 云函数环境支持。</p><p>入参限制：与 Value 字段互斥，指定非空 ValueFrom.FieldRef.FieldPath 时 Value 必须为空；单函数最多支持 100 条 Secret 引用，且全部环境变量（字面量与引用声明）规范化 JSON 总大小不超过 32 KiB。</p><p>查询函数（GetFunction）返回结果中，可通过 ValueFrom.FieldRef.FieldPath 是否非空判断该变量是否为引用变量。</p>
    */
    @SerializedName("ValueFrom")
    @Expose
    private VariableValueFrom ValueFrom;

    /**
     * Get <p>变量的名称</p> 
     * @return Key <p>变量的名称</p>
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>变量的名称</p>
     * @param Key <p>变量的名称</p>
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>变量的值</p> 
     * @return Value <p>变量的值</p>
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set <p>变量的值</p>
     * @param Value <p>变量的值</p>
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    /**
     * Get <p>环境变量引用来源，用于通过 FieldRef 引用环境级 Secret。仅 CBF 云函数环境支持。</p><p>入参限制：与 Value 字段互斥，指定非空 ValueFrom.FieldRef.FieldPath 时 Value 必须为空；单函数最多支持 100 条 Secret 引用，且全部环境变量（字面量与引用声明）规范化 JSON 总大小不超过 32 KiB。</p><p>查询函数（GetFunction）返回结果中，可通过 ValueFrom.FieldRef.FieldPath 是否非空判断该变量是否为引用变量。</p> 
     * @return ValueFrom <p>环境变量引用来源，用于通过 FieldRef 引用环境级 Secret。仅 CBF 云函数环境支持。</p><p>入参限制：与 Value 字段互斥，指定非空 ValueFrom.FieldRef.FieldPath 时 Value 必须为空；单函数最多支持 100 条 Secret 引用，且全部环境变量（字面量与引用声明）规范化 JSON 总大小不超过 32 KiB。</p><p>查询函数（GetFunction）返回结果中，可通过 ValueFrom.FieldRef.FieldPath 是否非空判断该变量是否为引用变量。</p>
     */
    public VariableValueFrom getValueFrom() {
        return this.ValueFrom;
    }

    /**
     * Set <p>环境变量引用来源，用于通过 FieldRef 引用环境级 Secret。仅 CBF 云函数环境支持。</p><p>入参限制：与 Value 字段互斥，指定非空 ValueFrom.FieldRef.FieldPath 时 Value 必须为空；单函数最多支持 100 条 Secret 引用，且全部环境变量（字面量与引用声明）规范化 JSON 总大小不超过 32 KiB。</p><p>查询函数（GetFunction）返回结果中，可通过 ValueFrom.FieldRef.FieldPath 是否非空判断该变量是否为引用变量。</p>
     * @param ValueFrom <p>环境变量引用来源，用于通过 FieldRef 引用环境级 Secret。仅 CBF 云函数环境支持。</p><p>入参限制：与 Value 字段互斥，指定非空 ValueFrom.FieldRef.FieldPath 时 Value 必须为空；单函数最多支持 100 条 Secret 引用，且全部环境变量（字面量与引用声明）规范化 JSON 总大小不超过 32 KiB。</p><p>查询函数（GetFunction）返回结果中，可通过 ValueFrom.FieldRef.FieldPath 是否非空判断该变量是否为引用变量。</p>
     */
    public void setValueFrom(VariableValueFrom ValueFrom) {
        this.ValueFrom = ValueFrom;
    }

    public Variable() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Variable(Variable source) {
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Value != null) {
            this.Value = new String(source.Value);
        }
        if (source.ValueFrom != null) {
            this.ValueFrom = new VariableValueFrom(source.ValueFrom);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamObj(map, prefix + "ValueFrom.", this.ValueFrom);

    }
}

