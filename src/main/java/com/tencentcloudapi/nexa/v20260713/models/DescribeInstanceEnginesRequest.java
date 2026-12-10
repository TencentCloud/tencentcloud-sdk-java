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
package com.tencentcloudapi.nexa.v20260713.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeInstanceEnginesRequest extends AbstractModel {

    /**
    * <p>实例ID</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>引擎类型筛选，区分大小写。取值：Nexa-数据库引擎、Analysis-分析引擎、Search-搜索引擎。不传返回全部引擎。不支持按 WideTable 筛选，传其他值返回 InvalidParameterValue</p>
    */
    @SerializedName("EngineType")
    @Expose
    private String EngineType;

    /**
     * Get <p>实例ID</p> 
     * @return InstanceId <p>实例ID</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例ID</p>
     * @param InstanceId <p>实例ID</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>引擎类型筛选，区分大小写。取值：Nexa-数据库引擎、Analysis-分析引擎、Search-搜索引擎。不传返回全部引擎。不支持按 WideTable 筛选，传其他值返回 InvalidParameterValue</p> 
     * @return EngineType <p>引擎类型筛选，区分大小写。取值：Nexa-数据库引擎、Analysis-分析引擎、Search-搜索引擎。不传返回全部引擎。不支持按 WideTable 筛选，传其他值返回 InvalidParameterValue</p>
     */
    public String getEngineType() {
        return this.EngineType;
    }

    /**
     * Set <p>引擎类型筛选，区分大小写。取值：Nexa-数据库引擎、Analysis-分析引擎、Search-搜索引擎。不传返回全部引擎。不支持按 WideTable 筛选，传其他值返回 InvalidParameterValue</p>
     * @param EngineType <p>引擎类型筛选，区分大小写。取值：Nexa-数据库引擎、Analysis-分析引擎、Search-搜索引擎。不传返回全部引擎。不支持按 WideTable 筛选，传其他值返回 InvalidParameterValue</p>
     */
    public void setEngineType(String EngineType) {
        this.EngineType = EngineType;
    }

    public DescribeInstanceEnginesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeInstanceEnginesRequest(DescribeInstanceEnginesRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.EngineType != null) {
            this.EngineType = new String(source.EngineType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "EngineType", this.EngineType);

    }
}

