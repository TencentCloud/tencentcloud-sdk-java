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
package com.tencentcloudapi.ioa.v20220601.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RulePayloadItem extends AbstractModel {

    /**
    * <p>条件字段名，须为该接口条件字段声明中已注册的 Key；与 Option、Value 组成叶子条件，Groups 为空时生效，未注册会返回字段未注册错误</p>
    */
    @SerializedName("FieldKey")
    @Expose
    private String FieldKey;

    /**
    * <p>条件操作符。通用取值：eq、neq、like、nlike、ilike（包含文本，不区分大小写）、nilike、gt、lt、egt、elt、any（数组列）；like/ilike 按字面子串匹配，% 与 _ 会转义。具体字段可用操作符以该接口条件字段声明的子集为准，未声明的操作符会被拒绝</p>
    */
    @SerializedName("Option")
    @Expose
    private String Option;

    /**
    * <p>条件值列表，同一条件多个值之间按 OR 连接（等价 IN 语义）；为空时该条件被跳过；模糊匹配时自动包裹 % 并转义通配符</p>
    */
    @SerializedName("Value")
    @Expose
    private String [] Value;

    /**
    * <p>嵌套条件组，递归引用本结构；非空时本节点为分组节点，组内条件由本节点的 RelateOption 连接，叶子节点传空数组</p>
    */
    @SerializedName("Groups")
    @Expose
    private RulePayloadItem [] Groups;

    /**
    * <p>组内条件关系操作符，取值 and 或 or，用于当前节点下多个子条件（含嵌套组）的连接；子条件多于 1 个时必须显式指定</p>
    */
    @SerializedName("RelateOption")
    @Expose
    private String RelateOption;

    /**
    * <p>条件值类型，取值 string、int、float、bool、json；用于条件值的校验与转换</p>
    */
    @SerializedName("ValueType")
    @Expose
    private String ValueType;

    /**
     * Get <p>条件字段名，须为该接口条件字段声明中已注册的 Key；与 Option、Value 组成叶子条件，Groups 为空时生效，未注册会返回字段未注册错误</p> 
     * @return FieldKey <p>条件字段名，须为该接口条件字段声明中已注册的 Key；与 Option、Value 组成叶子条件，Groups 为空时生效，未注册会返回字段未注册错误</p>
     */
    public String getFieldKey() {
        return this.FieldKey;
    }

    /**
     * Set <p>条件字段名，须为该接口条件字段声明中已注册的 Key；与 Option、Value 组成叶子条件，Groups 为空时生效，未注册会返回字段未注册错误</p>
     * @param FieldKey <p>条件字段名，须为该接口条件字段声明中已注册的 Key；与 Option、Value 组成叶子条件，Groups 为空时生效，未注册会返回字段未注册错误</p>
     */
    public void setFieldKey(String FieldKey) {
        this.FieldKey = FieldKey;
    }

    /**
     * Get <p>条件操作符。通用取值：eq、neq、like、nlike、ilike（包含文本，不区分大小写）、nilike、gt、lt、egt、elt、any（数组列）；like/ilike 按字面子串匹配，% 与 _ 会转义。具体字段可用操作符以该接口条件字段声明的子集为准，未声明的操作符会被拒绝</p> 
     * @return Option <p>条件操作符。通用取值：eq、neq、like、nlike、ilike（包含文本，不区分大小写）、nilike、gt、lt、egt、elt、any（数组列）；like/ilike 按字面子串匹配，% 与 _ 会转义。具体字段可用操作符以该接口条件字段声明的子集为准，未声明的操作符会被拒绝</p>
     */
    public String getOption() {
        return this.Option;
    }

    /**
     * Set <p>条件操作符。通用取值：eq、neq、like、nlike、ilike（包含文本，不区分大小写）、nilike、gt、lt、egt、elt、any（数组列）；like/ilike 按字面子串匹配，% 与 _ 会转义。具体字段可用操作符以该接口条件字段声明的子集为准，未声明的操作符会被拒绝</p>
     * @param Option <p>条件操作符。通用取值：eq、neq、like、nlike、ilike（包含文本，不区分大小写）、nilike、gt、lt、egt、elt、any（数组列）；like/ilike 按字面子串匹配，% 与 _ 会转义。具体字段可用操作符以该接口条件字段声明的子集为准，未声明的操作符会被拒绝</p>
     */
    public void setOption(String Option) {
        this.Option = Option;
    }

    /**
     * Get <p>条件值列表，同一条件多个值之间按 OR 连接（等价 IN 语义）；为空时该条件被跳过；模糊匹配时自动包裹 % 并转义通配符</p> 
     * @return Value <p>条件值列表，同一条件多个值之间按 OR 连接（等价 IN 语义）；为空时该条件被跳过；模糊匹配时自动包裹 % 并转义通配符</p>
     */
    public String [] getValue() {
        return this.Value;
    }

    /**
     * Set <p>条件值列表，同一条件多个值之间按 OR 连接（等价 IN 语义）；为空时该条件被跳过；模糊匹配时自动包裹 % 并转义通配符</p>
     * @param Value <p>条件值列表，同一条件多个值之间按 OR 连接（等价 IN 语义）；为空时该条件被跳过；模糊匹配时自动包裹 % 并转义通配符</p>
     */
    public void setValue(String [] Value) {
        this.Value = Value;
    }

    /**
     * Get <p>嵌套条件组，递归引用本结构；非空时本节点为分组节点，组内条件由本节点的 RelateOption 连接，叶子节点传空数组</p> 
     * @return Groups <p>嵌套条件组，递归引用本结构；非空时本节点为分组节点，组内条件由本节点的 RelateOption 连接，叶子节点传空数组</p>
     */
    public RulePayloadItem [] getGroups() {
        return this.Groups;
    }

    /**
     * Set <p>嵌套条件组，递归引用本结构；非空时本节点为分组节点，组内条件由本节点的 RelateOption 连接，叶子节点传空数组</p>
     * @param Groups <p>嵌套条件组，递归引用本结构；非空时本节点为分组节点，组内条件由本节点的 RelateOption 连接，叶子节点传空数组</p>
     */
    public void setGroups(RulePayloadItem [] Groups) {
        this.Groups = Groups;
    }

    /**
     * Get <p>组内条件关系操作符，取值 and 或 or，用于当前节点下多个子条件（含嵌套组）的连接；子条件多于 1 个时必须显式指定</p> 
     * @return RelateOption <p>组内条件关系操作符，取值 and 或 or，用于当前节点下多个子条件（含嵌套组）的连接；子条件多于 1 个时必须显式指定</p>
     */
    public String getRelateOption() {
        return this.RelateOption;
    }

    /**
     * Set <p>组内条件关系操作符，取值 and 或 or，用于当前节点下多个子条件（含嵌套组）的连接；子条件多于 1 个时必须显式指定</p>
     * @param RelateOption <p>组内条件关系操作符，取值 and 或 or，用于当前节点下多个子条件（含嵌套组）的连接；子条件多于 1 个时必须显式指定</p>
     */
    public void setRelateOption(String RelateOption) {
        this.RelateOption = RelateOption;
    }

    /**
     * Get <p>条件值类型，取值 string、int、float、bool、json；用于条件值的校验与转换</p> 
     * @return ValueType <p>条件值类型，取值 string、int、float、bool、json；用于条件值的校验与转换</p>
     */
    public String getValueType() {
        return this.ValueType;
    }

    /**
     * Set <p>条件值类型，取值 string、int、float、bool、json；用于条件值的校验与转换</p>
     * @param ValueType <p>条件值类型，取值 string、int、float、bool、json；用于条件值的校验与转换</p>
     */
    public void setValueType(String ValueType) {
        this.ValueType = ValueType;
    }

    public RulePayloadItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RulePayloadItem(RulePayloadItem source) {
        if (source.FieldKey != null) {
            this.FieldKey = new String(source.FieldKey);
        }
        if (source.Option != null) {
            this.Option = new String(source.Option);
        }
        if (source.Value != null) {
            this.Value = new String[source.Value.length];
            for (int i = 0; i < source.Value.length; i++) {
                this.Value[i] = new String(source.Value[i]);
            }
        }
        if (source.Groups != null) {
            this.Groups = new RulePayloadItem[source.Groups.length];
            for (int i = 0; i < source.Groups.length; i++) {
                this.Groups[i] = new RulePayloadItem(source.Groups[i]);
            }
        }
        if (source.RelateOption != null) {
            this.RelateOption = new String(source.RelateOption);
        }
        if (source.ValueType != null) {
            this.ValueType = new String(source.ValueType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FieldKey", this.FieldKey);
        this.setParamSimple(map, prefix + "Option", this.Option);
        this.setParamArraySimple(map, prefix + "Value.", this.Value);
        this.setParamArrayObj(map, prefix + "Groups.", this.Groups);
        this.setParamSimple(map, prefix + "RelateOption", this.RelateOption);
        this.setParamSimple(map, prefix + "ValueType", this.ValueType);

    }
}

