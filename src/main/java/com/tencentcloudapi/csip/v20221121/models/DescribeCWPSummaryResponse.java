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

public class DescribeCWPSummaryResponse extends AbstractModel {

    /**
    * <p>暴露机器数量</p>
    */
    @SerializedName("ExposedMachineCount")
    @Expose
    private Long ExposedMachineCount;

    /**
    * <p>未安装主机安全Agent的机器数量</p>
    */
    @SerializedName("UninstalledAgentCount")
    @Expose
    private Long UninstalledAgentCount;

    /**
    * <p>Agent已离线的机器数量</p>
    */
    @SerializedName("OfflineAgentCount")
    @Expose
    private Long OfflineAgentCount;

    /**
    * <p>基础版的机器数量</p>
    */
    @SerializedName("UnauthorizedAgentCount")
    @Expose
    private Long UnauthorizedAgentCount;

    /**
    * <p>新机器数量（最近15天）</p>
    */
    @SerializedName("NewMachineCount")
    @Expose
    private Long NewMachineCount;

    /**
    * <p>未防护机器数量</p>
    */
    @SerializedName("NotProtectedCount")
    @Expose
    private Long NotProtectedCount;

    /**
    * <p>多云主机统计</p>
    */
    @SerializedName("CloudMachineInfo")
    @Expose
    private CloudMachineInfo [] CloudMachineInfo;

    /**
    * <p>剩余配额</p>
    */
    @SerializedName("LeftQuota")
    @Expose
    private Long LeftQuota;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>暴露机器数量</p> 
     * @return ExposedMachineCount <p>暴露机器数量</p>
     */
    public Long getExposedMachineCount() {
        return this.ExposedMachineCount;
    }

    /**
     * Set <p>暴露机器数量</p>
     * @param ExposedMachineCount <p>暴露机器数量</p>
     */
    public void setExposedMachineCount(Long ExposedMachineCount) {
        this.ExposedMachineCount = ExposedMachineCount;
    }

    /**
     * Get <p>未安装主机安全Agent的机器数量</p> 
     * @return UninstalledAgentCount <p>未安装主机安全Agent的机器数量</p>
     */
    public Long getUninstalledAgentCount() {
        return this.UninstalledAgentCount;
    }

    /**
     * Set <p>未安装主机安全Agent的机器数量</p>
     * @param UninstalledAgentCount <p>未安装主机安全Agent的机器数量</p>
     */
    public void setUninstalledAgentCount(Long UninstalledAgentCount) {
        this.UninstalledAgentCount = UninstalledAgentCount;
    }

    /**
     * Get <p>Agent已离线的机器数量</p> 
     * @return OfflineAgentCount <p>Agent已离线的机器数量</p>
     */
    public Long getOfflineAgentCount() {
        return this.OfflineAgentCount;
    }

    /**
     * Set <p>Agent已离线的机器数量</p>
     * @param OfflineAgentCount <p>Agent已离线的机器数量</p>
     */
    public void setOfflineAgentCount(Long OfflineAgentCount) {
        this.OfflineAgentCount = OfflineAgentCount;
    }

    /**
     * Get <p>基础版的机器数量</p> 
     * @return UnauthorizedAgentCount <p>基础版的机器数量</p>
     */
    public Long getUnauthorizedAgentCount() {
        return this.UnauthorizedAgentCount;
    }

    /**
     * Set <p>基础版的机器数量</p>
     * @param UnauthorizedAgentCount <p>基础版的机器数量</p>
     */
    public void setUnauthorizedAgentCount(Long UnauthorizedAgentCount) {
        this.UnauthorizedAgentCount = UnauthorizedAgentCount;
    }

    /**
     * Get <p>新机器数量（最近15天）</p> 
     * @return NewMachineCount <p>新机器数量（最近15天）</p>
     */
    public Long getNewMachineCount() {
        return this.NewMachineCount;
    }

    /**
     * Set <p>新机器数量（最近15天）</p>
     * @param NewMachineCount <p>新机器数量（最近15天）</p>
     */
    public void setNewMachineCount(Long NewMachineCount) {
        this.NewMachineCount = NewMachineCount;
    }

    /**
     * Get <p>未防护机器数量</p> 
     * @return NotProtectedCount <p>未防护机器数量</p>
     */
    public Long getNotProtectedCount() {
        return this.NotProtectedCount;
    }

    /**
     * Set <p>未防护机器数量</p>
     * @param NotProtectedCount <p>未防护机器数量</p>
     */
    public void setNotProtectedCount(Long NotProtectedCount) {
        this.NotProtectedCount = NotProtectedCount;
    }

    /**
     * Get <p>多云主机统计</p> 
     * @return CloudMachineInfo <p>多云主机统计</p>
     */
    public CloudMachineInfo [] getCloudMachineInfo() {
        return this.CloudMachineInfo;
    }

    /**
     * Set <p>多云主机统计</p>
     * @param CloudMachineInfo <p>多云主机统计</p>
     */
    public void setCloudMachineInfo(CloudMachineInfo [] CloudMachineInfo) {
        this.CloudMachineInfo = CloudMachineInfo;
    }

    /**
     * Get <p>剩余配额</p> 
     * @return LeftQuota <p>剩余配额</p>
     */
    public Long getLeftQuota() {
        return this.LeftQuota;
    }

    /**
     * Set <p>剩余配额</p>
     * @param LeftQuota <p>剩余配额</p>
     */
    public void setLeftQuota(Long LeftQuota) {
        this.LeftQuota = LeftQuota;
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

    public DescribeCWPSummaryResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCWPSummaryResponse(DescribeCWPSummaryResponse source) {
        if (source.ExposedMachineCount != null) {
            this.ExposedMachineCount = new Long(source.ExposedMachineCount);
        }
        if (source.UninstalledAgentCount != null) {
            this.UninstalledAgentCount = new Long(source.UninstalledAgentCount);
        }
        if (source.OfflineAgentCount != null) {
            this.OfflineAgentCount = new Long(source.OfflineAgentCount);
        }
        if (source.UnauthorizedAgentCount != null) {
            this.UnauthorizedAgentCount = new Long(source.UnauthorizedAgentCount);
        }
        if (source.NewMachineCount != null) {
            this.NewMachineCount = new Long(source.NewMachineCount);
        }
        if (source.NotProtectedCount != null) {
            this.NotProtectedCount = new Long(source.NotProtectedCount);
        }
        if (source.CloudMachineInfo != null) {
            this.CloudMachineInfo = new CloudMachineInfo[source.CloudMachineInfo.length];
            for (int i = 0; i < source.CloudMachineInfo.length; i++) {
                this.CloudMachineInfo[i] = new CloudMachineInfo(source.CloudMachineInfo[i]);
            }
        }
        if (source.LeftQuota != null) {
            this.LeftQuota = new Long(source.LeftQuota);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ExposedMachineCount", this.ExposedMachineCount);
        this.setParamSimple(map, prefix + "UninstalledAgentCount", this.UninstalledAgentCount);
        this.setParamSimple(map, prefix + "OfflineAgentCount", this.OfflineAgentCount);
        this.setParamSimple(map, prefix + "UnauthorizedAgentCount", this.UnauthorizedAgentCount);
        this.setParamSimple(map, prefix + "NewMachineCount", this.NewMachineCount);
        this.setParamSimple(map, prefix + "NotProtectedCount", this.NotProtectedCount);
        this.setParamArrayObj(map, prefix + "CloudMachineInfo.", this.CloudMachineInfo);
        this.setParamSimple(map, prefix + "LeftQuota", this.LeftQuota);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

