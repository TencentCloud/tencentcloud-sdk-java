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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWLLMParamRewriteCondition extends AbstractModel {

    /**
    * 位置。规则取值：
- req-body：请求 Body
- req-query：请求 Query
- resp-body：响应 Body
条件还可以取 req-header、resp-header。请求阶段只能使用请求侧位置，响应阶段只能使用响应侧位置。Header 键名不区分大小写。
    */
    @SerializedName("Location")
    @Expose
    private String Location;

    /**
    * 参数路径。最大 128 字符。未转义的点号表示分层，反斜杠加点表示键名里的点。不支持数组下标。旧结构中，请求 Body 最多 1 个未转义点号，响应 Body 最多 2 个。有序规则的路径最多 5 段。查询参数不能分层，只允许字母、数字、下划线和中划线。
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * 比较方式。取值：
- eq：等于
- ne：不等于
- exists：字段存在
- absent：字段不存在
等于和不等于需要 Value。存在和不存在不要传 Value。
    */
    @SerializedName("Operator")
    @Expose
    private String Operator;

    /**
    * 条件值类型。取值：string、number、boolean、json。等于和不等于未传时按 string 处理。
    */
    @SerializedName("ValueType")
    @Expose
    private String ValueType;

    /**
    * 参数值。按 JSON 书写，长度不超过 4096 字节。字符串、数字、布尔、对象或数组直接写 JSON 值。等于和不等于时必填；存在、不存在和删除时不要传。旧结构重命名时，该字段是新的参数路径字符串。有序规则重命名使用 NewKey，不要传本字段。
    */
    @SerializedName("Value")
    @Expose
    private String Value;

    /**
     * Get 位置。规则取值：
- req-body：请求 Body
- req-query：请求 Query
- resp-body：响应 Body
条件还可以取 req-header、resp-header。请求阶段只能使用请求侧位置，响应阶段只能使用响应侧位置。Header 键名不区分大小写。 
     * @return Location 位置。规则取值：
- req-body：请求 Body
- req-query：请求 Query
- resp-body：响应 Body
条件还可以取 req-header、resp-header。请求阶段只能使用请求侧位置，响应阶段只能使用响应侧位置。Header 键名不区分大小写。
     */
    public String getLocation() {
        return this.Location;
    }

    /**
     * Set 位置。规则取值：
- req-body：请求 Body
- req-query：请求 Query
- resp-body：响应 Body
条件还可以取 req-header、resp-header。请求阶段只能使用请求侧位置，响应阶段只能使用响应侧位置。Header 键名不区分大小写。
     * @param Location 位置。规则取值：
- req-body：请求 Body
- req-query：请求 Query
- resp-body：响应 Body
条件还可以取 req-header、resp-header。请求阶段只能使用请求侧位置，响应阶段只能使用响应侧位置。Header 键名不区分大小写。
     */
    public void setLocation(String Location) {
        this.Location = Location;
    }

    /**
     * Get 参数路径。最大 128 字符。未转义的点号表示分层，反斜杠加点表示键名里的点。不支持数组下标。旧结构中，请求 Body 最多 1 个未转义点号，响应 Body 最多 2 个。有序规则的路径最多 5 段。查询参数不能分层，只允许字母、数字、下划线和中划线。 
     * @return Key 参数路径。最大 128 字符。未转义的点号表示分层，反斜杠加点表示键名里的点。不支持数组下标。旧结构中，请求 Body 最多 1 个未转义点号，响应 Body 最多 2 个。有序规则的路径最多 5 段。查询参数不能分层，只允许字母、数字、下划线和中划线。
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set 参数路径。最大 128 字符。未转义的点号表示分层，反斜杠加点表示键名里的点。不支持数组下标。旧结构中，请求 Body 最多 1 个未转义点号，响应 Body 最多 2 个。有序规则的路径最多 5 段。查询参数不能分层，只允许字母、数字、下划线和中划线。
     * @param Key 参数路径。最大 128 字符。未转义的点号表示分层，反斜杠加点表示键名里的点。不支持数组下标。旧结构中，请求 Body 最多 1 个未转义点号，响应 Body 最多 2 个。有序规则的路径最多 5 段。查询参数不能分层，只允许字母、数字、下划线和中划线。
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get 比较方式。取值：
- eq：等于
- ne：不等于
- exists：字段存在
- absent：字段不存在
等于和不等于需要 Value。存在和不存在不要传 Value。 
     * @return Operator 比较方式。取值：
- eq：等于
- ne：不等于
- exists：字段存在
- absent：字段不存在
等于和不等于需要 Value。存在和不存在不要传 Value。
     */
    public String getOperator() {
        return this.Operator;
    }

    /**
     * Set 比较方式。取值：
- eq：等于
- ne：不等于
- exists：字段存在
- absent：字段不存在
等于和不等于需要 Value。存在和不存在不要传 Value。
     * @param Operator 比较方式。取值：
- eq：等于
- ne：不等于
- exists：字段存在
- absent：字段不存在
等于和不等于需要 Value。存在和不存在不要传 Value。
     */
    public void setOperator(String Operator) {
        this.Operator = Operator;
    }

    /**
     * Get 条件值类型。取值：string、number、boolean、json。等于和不等于未传时按 string 处理。 
     * @return ValueType 条件值类型。取值：string、number、boolean、json。等于和不等于未传时按 string 处理。
     */
    public String getValueType() {
        return this.ValueType;
    }

    /**
     * Set 条件值类型。取值：string、number、boolean、json。等于和不等于未传时按 string 处理。
     * @param ValueType 条件值类型。取值：string、number、boolean、json。等于和不等于未传时按 string 处理。
     */
    public void setValueType(String ValueType) {
        this.ValueType = ValueType;
    }

    /**
     * Get 参数值。按 JSON 书写，长度不超过 4096 字节。字符串、数字、布尔、对象或数组直接写 JSON 值。等于和不等于时必填；存在、不存在和删除时不要传。旧结构重命名时，该字段是新的参数路径字符串。有序规则重命名使用 NewKey，不要传本字段。 
     * @return Value 参数值。按 JSON 书写，长度不超过 4096 字节。字符串、数字、布尔、对象或数组直接写 JSON 值。等于和不等于时必填；存在、不存在和删除时不要传。旧结构重命名时，该字段是新的参数路径字符串。有序规则重命名使用 NewKey，不要传本字段。
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set 参数值。按 JSON 书写，长度不超过 4096 字节。字符串、数字、布尔、对象或数组直接写 JSON 值。等于和不等于时必填；存在、不存在和删除时不要传。旧结构重命名时，该字段是新的参数路径字符串。有序规则重命名使用 NewKey，不要传本字段。
     * @param Value 参数值。按 JSON 书写，长度不超过 4096 字节。字符串、数字、布尔、对象或数组直接写 JSON 值。等于和不等于时必填；存在、不存在和删除时不要传。旧结构重命名时，该字段是新的参数路径字符串。有序规则重命名使用 NewKey，不要传本字段。
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    public AIGWLLMParamRewriteCondition() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMParamRewriteCondition(AIGWLLMParamRewriteCondition source) {
        if (source.Location != null) {
            this.Location = new String(source.Location);
        }
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Operator != null) {
            this.Operator = new String(source.Operator);
        }
        if (source.ValueType != null) {
            this.ValueType = new String(source.ValueType);
        }
        if (source.Value != null) {
            this.Value = new String(source.Value);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Location", this.Location);
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Operator", this.Operator);
        this.setParamSimple(map, prefix + "ValueType", this.ValueType);
        this.setParamSimple(map, prefix + "Value", this.Value);

    }
}

