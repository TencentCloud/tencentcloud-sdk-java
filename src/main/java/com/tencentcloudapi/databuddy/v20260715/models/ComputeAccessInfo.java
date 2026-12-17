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

public class ComputeAccessInfo extends AbstractModel {

    /**
    * 接入连接详情
    */
    @SerializedName("AccessConnectionDetail")
    @Expose
    private String AccessConnectionDetail;

    /**
    * 接入方式类型。枚举值：0（未指定）、1（引擎 JDBC 连接）、2（引擎 ODBC 连接）
    */
    @SerializedName("AccessType")
    @Expose
    private Long AccessType;

    /**
     * Get 接入连接详情 
     * @return AccessConnectionDetail 接入连接详情
     */
    public String getAccessConnectionDetail() {
        return this.AccessConnectionDetail;
    }

    /**
     * Set 接入连接详情
     * @param AccessConnectionDetail 接入连接详情
     */
    public void setAccessConnectionDetail(String AccessConnectionDetail) {
        this.AccessConnectionDetail = AccessConnectionDetail;
    }

    /**
     * Get 接入方式类型。枚举值：0（未指定）、1（引擎 JDBC 连接）、2（引擎 ODBC 连接） 
     * @return AccessType 接入方式类型。枚举值：0（未指定）、1（引擎 JDBC 连接）、2（引擎 ODBC 连接）
     */
    public Long getAccessType() {
        return this.AccessType;
    }

    /**
     * Set 接入方式类型。枚举值：0（未指定）、1（引擎 JDBC 连接）、2（引擎 ODBC 连接）
     * @param AccessType 接入方式类型。枚举值：0（未指定）、1（引擎 JDBC 连接）、2（引擎 ODBC 连接）
     */
    public void setAccessType(Long AccessType) {
        this.AccessType = AccessType;
    }

    public ComputeAccessInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComputeAccessInfo(ComputeAccessInfo source) {
        if (source.AccessConnectionDetail != null) {
            this.AccessConnectionDetail = new String(source.AccessConnectionDetail);
        }
        if (source.AccessType != null) {
            this.AccessType = new Long(source.AccessType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AccessConnectionDetail", this.AccessConnectionDetail);
        this.setParamSimple(map, prefix + "AccessType", this.AccessType);

    }
}

