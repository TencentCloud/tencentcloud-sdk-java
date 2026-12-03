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

public class VariableValueFrom extends AbstractModel {

    /**
    * <p>引用的字段路径配置对象，用于指定引用的环境级 Secret 路径与是否可选。</p>
    */
    @SerializedName("FieldRef")
    @Expose
    private VariableFieldRef FieldRef;

    /**
     * Get <p>引用的字段路径配置对象，用于指定引用的环境级 Secret 路径与是否可选。</p> 
     * @return FieldRef <p>引用的字段路径配置对象，用于指定引用的环境级 Secret 路径与是否可选。</p>
     */
    public VariableFieldRef getFieldRef() {
        return this.FieldRef;
    }

    /**
     * Set <p>引用的字段路径配置对象，用于指定引用的环境级 Secret 路径与是否可选。</p>
     * @param FieldRef <p>引用的字段路径配置对象，用于指定引用的环境级 Secret 路径与是否可选。</p>
     */
    public void setFieldRef(VariableFieldRef FieldRef) {
        this.FieldRef = FieldRef;
    }

    public VariableValueFrom() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VariableValueFrom(VariableValueFrom source) {
        if (source.FieldRef != null) {
            this.FieldRef = new VariableFieldRef(source.FieldRef);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "FieldRef.", this.FieldRef);

    }
}

