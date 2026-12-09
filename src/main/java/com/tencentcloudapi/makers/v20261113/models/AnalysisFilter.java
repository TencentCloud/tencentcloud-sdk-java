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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AnalysisFilter extends AbstractModel {

    /**
    * <p>过滤字段名，如 domain、host、functionName</p>
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>运算符：equals、notEquals、include、notInclude、startWith、notStartWith、endWith、notEndWith</p>
    */
    @SerializedName("Operator")
    @Expose
    private String Operator;

    /**
    * <p>过滤值列表</p>
    */
    @SerializedName("Value")
    @Expose
    private String [] Value;

    /**
     * Get <p>过滤字段名，如 domain、host、functionName</p> 
     * @return Key <p>过滤字段名，如 domain、host、functionName</p>
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>过滤字段名，如 domain、host、functionName</p>
     * @param Key <p>过滤字段名，如 domain、host、functionName</p>
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>运算符：equals、notEquals、include、notInclude、startWith、notStartWith、endWith、notEndWith</p> 
     * @return Operator <p>运算符：equals、notEquals、include、notInclude、startWith、notStartWith、endWith、notEndWith</p>
     */
    public String getOperator() {
        return this.Operator;
    }

    /**
     * Set <p>运算符：equals、notEquals、include、notInclude、startWith、notStartWith、endWith、notEndWith</p>
     * @param Operator <p>运算符：equals、notEquals、include、notInclude、startWith、notStartWith、endWith、notEndWith</p>
     */
    public void setOperator(String Operator) {
        this.Operator = Operator;
    }

    /**
     * Get <p>过滤值列表</p> 
     * @return Value <p>过滤值列表</p>
     */
    public String [] getValue() {
        return this.Value;
    }

    /**
     * Set <p>过滤值列表</p>
     * @param Value <p>过滤值列表</p>
     */
    public void setValue(String [] Value) {
        this.Value = Value;
    }

    public AnalysisFilter() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AnalysisFilter(AnalysisFilter source) {
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Operator != null) {
            this.Operator = new String(source.Operator);
        }
        if (source.Value != null) {
            this.Value = new String[source.Value.length];
            for (int i = 0; i < source.Value.length; i++) {
                this.Value[i] = new String(source.Value[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Operator", this.Operator);
        this.setParamArraySimple(map, prefix + "Value.", this.Value);

    }
}

