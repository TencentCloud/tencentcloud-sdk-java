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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeLogAnalysisAccessConfigResponse extends AbstractModel {

    /**
    * <p>LogAccessList 的日志格式版本。多成员时取第一个成员</p>枚举值：1：老版2：新版
    */
    @SerializedName("ActiveVersion")
    @Expose
    private Long ActiveVersion;

    /**
    * <p>存储页、投递页使用的当前可配置产品，结构同 LogAccessList。按成员合并：先取 LogAccessList，再补上 V1LogAccessList 里尚未出现的产品（V2 上即主机、容器等）。同一产品以 LogAccessList 整条为准，不并入老版历史分组。V1 账号与 LogAccessList 相同</p>
    */
    @SerializedName("ConfigLogAccessList")
    @Expose
    private LogAccessSourceEntry [] ConfigLogAccessList;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>LogAccessList 的日志格式版本。多成员时取第一个成员</p>枚举值：1：老版2：新版 
     * @return ActiveVersion <p>LogAccessList 的日志格式版本。多成员时取第一个成员</p>枚举值：1：老版2：新版
     */
    public Long getActiveVersion() {
        return this.ActiveVersion;
    }

    /**
     * Set <p>LogAccessList 的日志格式版本。多成员时取第一个成员</p>枚举值：1：老版2：新版
     * @param ActiveVersion <p>LogAccessList 的日志格式版本。多成员时取第一个成员</p>枚举值：1：老版2：新版
     */
    public void setActiveVersion(Long ActiveVersion) {
        this.ActiveVersion = ActiveVersion;
    }

    /**
     * Get <p>存储页、投递页使用的当前可配置产品，结构同 LogAccessList。按成员合并：先取 LogAccessList，再补上 V1LogAccessList 里尚未出现的产品（V2 上即主机、容器等）。同一产品以 LogAccessList 整条为准，不并入老版历史分组。V1 账号与 LogAccessList 相同</p> 
     * @return ConfigLogAccessList <p>存储页、投递页使用的当前可配置产品，结构同 LogAccessList。按成员合并：先取 LogAccessList，再补上 V1LogAccessList 里尚未出现的产品（V2 上即主机、容器等）。同一产品以 LogAccessList 整条为准，不并入老版历史分组。V1 账号与 LogAccessList 相同</p>
     */
    public LogAccessSourceEntry [] getConfigLogAccessList() {
        return this.ConfigLogAccessList;
    }

    /**
     * Set <p>存储页、投递页使用的当前可配置产品，结构同 LogAccessList。按成员合并：先取 LogAccessList，再补上 V1LogAccessList 里尚未出现的产品（V2 上即主机、容器等）。同一产品以 LogAccessList 整条为准，不并入老版历史分组。V1 账号与 LogAccessList 相同</p>
     * @param ConfigLogAccessList <p>存储页、投递页使用的当前可配置产品，结构同 LogAccessList。按成员合并：先取 LogAccessList，再补上 V1LogAccessList 里尚未出现的产品（V2 上即主机、容器等）。同一产品以 LogAccessList 整条为准，不并入老版历史分组。V1 账号与 LogAccessList 相同</p>
     */
    public void setConfigLogAccessList(LogAccessSourceEntry [] ConfigLogAccessList) {
        this.ConfigLogAccessList = ConfigLogAccessList;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribeLogAnalysisAccessConfigResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeLogAnalysisAccessConfigResponse(DescribeLogAnalysisAccessConfigResponse source) {
        if (source.ActiveVersion != null) {
            this.ActiveVersion = new Long(source.ActiveVersion);
        }
        if (source.ConfigLogAccessList != null) {
            this.ConfigLogAccessList = new LogAccessSourceEntry[source.ConfigLogAccessList.length];
            for (int i = 0; i < source.ConfigLogAccessList.length; i++) {
                this.ConfigLogAccessList[i] = new LogAccessSourceEntry(source.ConfigLogAccessList[i]);
            }
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ActiveVersion", this.ActiveVersion);
        this.setParamArrayObj(map, prefix + "ConfigLogAccessList.", this.ConfigLogAccessList);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

