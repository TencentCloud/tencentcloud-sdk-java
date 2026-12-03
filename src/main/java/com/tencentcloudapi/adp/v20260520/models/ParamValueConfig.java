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
package com.tencentcloudapi.adp.v20260520.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ParamValueConfig extends AbstractModel {

    /**
    * <p>参数配置来源</p><p>取值范围：[0, 2]</p><p>默认值：1</p><p>用户指定数据来源</p>
    */
    @SerializedName("ParamValueSource")
    @Expose
    private Long ParamValueSource;

    /**
    * <p>用户指定数据</p>
    */
    @SerializedName("FixedValue")
    @Expose
    private FixedValue FixedValue;

    /**
    * <p>系统参数来源</p>
    */
    @SerializedName("SystemVariable")
    @Expose
    private SystemVariable SystemVariable;

    /**
     * Get <p>参数配置来源</p><p>取值范围：[0, 2]</p><p>默认值：1</p><p>用户指定数据来源</p> 
     * @return ParamValueSource <p>参数配置来源</p><p>取值范围：[0, 2]</p><p>默认值：1</p><p>用户指定数据来源</p>
     */
    public Long getParamValueSource() {
        return this.ParamValueSource;
    }

    /**
     * Set <p>参数配置来源</p><p>取值范围：[0, 2]</p><p>默认值：1</p><p>用户指定数据来源</p>
     * @param ParamValueSource <p>参数配置来源</p><p>取值范围：[0, 2]</p><p>默认值：1</p><p>用户指定数据来源</p>
     */
    public void setParamValueSource(Long ParamValueSource) {
        this.ParamValueSource = ParamValueSource;
    }

    /**
     * Get <p>用户指定数据</p> 
     * @return FixedValue <p>用户指定数据</p>
     */
    public FixedValue getFixedValue() {
        return this.FixedValue;
    }

    /**
     * Set <p>用户指定数据</p>
     * @param FixedValue <p>用户指定数据</p>
     */
    public void setFixedValue(FixedValue FixedValue) {
        this.FixedValue = FixedValue;
    }

    /**
     * Get <p>系统参数来源</p> 
     * @return SystemVariable <p>系统参数来源</p>
     */
    public SystemVariable getSystemVariable() {
        return this.SystemVariable;
    }

    /**
     * Set <p>系统参数来源</p>
     * @param SystemVariable <p>系统参数来源</p>
     */
    public void setSystemVariable(SystemVariable SystemVariable) {
        this.SystemVariable = SystemVariable;
    }

    public ParamValueConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ParamValueConfig(ParamValueConfig source) {
        if (source.ParamValueSource != null) {
            this.ParamValueSource = new Long(source.ParamValueSource);
        }
        if (source.FixedValue != null) {
            this.FixedValue = new FixedValue(source.FixedValue);
        }
        if (source.SystemVariable != null) {
            this.SystemVariable = new SystemVariable(source.SystemVariable);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ParamValueSource", this.ParamValueSource);
        this.setParamObj(map, prefix + "FixedValue.", this.FixedValue);
        this.setParamObj(map, prefix + "SystemVariable.", this.SystemVariable);

    }
}

