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

public class DescribeInstanceNTSResponse extends AbstractModel {

    /**
    * <p>实例ID</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>服务状态。取值：running-运行中、enabling-开启中、disabling-关闭中、modifying-调整规格中、failed-异常（开启/关闭流程失败）、disabled-未开启</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>服务状态中文描述，可直接展示：运行中 / 开启中 / 关闭中 / 调整规格中 / 异常 / 未开启</p>
    */
    @SerializedName("StatusDesc")
    @Expose
    private String StatusDesc;

    /**
    * <p>单节点 CPU 核数，ntsmaster 与 nts 组件共用；未开启时为 0</p>
    */
    @SerializedName("Cpu")
    @Expose
    private Float Cpu;

    /**
    * <p>单节点内存大小(GB)，ntsmaster 与 nts 组件共用；未开启时为 0</p>
    */
    @SerializedName("Memory")
    @Expose
    private Float Memory;

    /**
    * <p>节点总数，为 ntsmaster（固定 2）与 nts 组件节点数之和；未开启时为 0</p>
    */
    @SerializedName("NodeCount")
    @Expose
    private Long NodeCount;

    /**
    * <p>服务版本，取实例内核版本</p>
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
    * <p>开通时间，为组件最近一次开启或调整规格的时间，格式 YYYY-MM-DD HH:mm:ss；未开启时为空字符串</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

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
     * Get <p>服务状态。取值：running-运行中、enabling-开启中、disabling-关闭中、modifying-调整规格中、failed-异常（开启/关闭流程失败）、disabled-未开启</p> 
     * @return Status <p>服务状态。取值：running-运行中、enabling-开启中、disabling-关闭中、modifying-调整规格中、failed-异常（开启/关闭流程失败）、disabled-未开启</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>服务状态。取值：running-运行中、enabling-开启中、disabling-关闭中、modifying-调整规格中、failed-异常（开启/关闭流程失败）、disabled-未开启</p>
     * @param Status <p>服务状态。取值：running-运行中、enabling-开启中、disabling-关闭中、modifying-调整规格中、failed-异常（开启/关闭流程失败）、disabled-未开启</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>服务状态中文描述，可直接展示：运行中 / 开启中 / 关闭中 / 调整规格中 / 异常 / 未开启</p> 
     * @return StatusDesc <p>服务状态中文描述，可直接展示：运行中 / 开启中 / 关闭中 / 调整规格中 / 异常 / 未开启</p>
     */
    public String getStatusDesc() {
        return this.StatusDesc;
    }

    /**
     * Set <p>服务状态中文描述，可直接展示：运行中 / 开启中 / 关闭中 / 调整规格中 / 异常 / 未开启</p>
     * @param StatusDesc <p>服务状态中文描述，可直接展示：运行中 / 开启中 / 关闭中 / 调整规格中 / 异常 / 未开启</p>
     */
    public void setStatusDesc(String StatusDesc) {
        this.StatusDesc = StatusDesc;
    }

    /**
     * Get <p>单节点 CPU 核数，ntsmaster 与 nts 组件共用；未开启时为 0</p> 
     * @return Cpu <p>单节点 CPU 核数，ntsmaster 与 nts 组件共用；未开启时为 0</p>
     */
    public Float getCpu() {
        return this.Cpu;
    }

    /**
     * Set <p>单节点 CPU 核数，ntsmaster 与 nts 组件共用；未开启时为 0</p>
     * @param Cpu <p>单节点 CPU 核数，ntsmaster 与 nts 组件共用；未开启时为 0</p>
     */
    public void setCpu(Float Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get <p>单节点内存大小(GB)，ntsmaster 与 nts 组件共用；未开启时为 0</p> 
     * @return Memory <p>单节点内存大小(GB)，ntsmaster 与 nts 组件共用；未开启时为 0</p>
     */
    public Float getMemory() {
        return this.Memory;
    }

    /**
     * Set <p>单节点内存大小(GB)，ntsmaster 与 nts 组件共用；未开启时为 0</p>
     * @param Memory <p>单节点内存大小(GB)，ntsmaster 与 nts 组件共用；未开启时为 0</p>
     */
    public void setMemory(Float Memory) {
        this.Memory = Memory;
    }

    /**
     * Get <p>节点总数，为 ntsmaster（固定 2）与 nts 组件节点数之和；未开启时为 0</p> 
     * @return NodeCount <p>节点总数，为 ntsmaster（固定 2）与 nts 组件节点数之和；未开启时为 0</p>
     */
    public Long getNodeCount() {
        return this.NodeCount;
    }

    /**
     * Set <p>节点总数，为 ntsmaster（固定 2）与 nts 组件节点数之和；未开启时为 0</p>
     * @param NodeCount <p>节点总数，为 ntsmaster（固定 2）与 nts 组件节点数之和；未开启时为 0</p>
     */
    public void setNodeCount(Long NodeCount) {
        this.NodeCount = NodeCount;
    }

    /**
     * Get <p>服务版本，取实例内核版本</p> 
     * @return Version <p>服务版本，取实例内核版本</p>
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set <p>服务版本，取实例内核版本</p>
     * @param Version <p>服务版本，取实例内核版本</p>
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    /**
     * Get <p>开通时间，为组件最近一次开启或调整规格的时间，格式 YYYY-MM-DD HH:mm:ss；未开启时为空字符串</p> 
     * @return CreateTime <p>开通时间，为组件最近一次开启或调整规格的时间，格式 YYYY-MM-DD HH:mm:ss；未开启时为空字符串</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>开通时间，为组件最近一次开启或调整规格的时间，格式 YYYY-MM-DD HH:mm:ss；未开启时为空字符串</p>
     * @param CreateTime <p>开通时间，为组件最近一次开启或调整规格的时间，格式 YYYY-MM-DD HH:mm:ss；未开启时为空字符串</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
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

    public DescribeInstanceNTSResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeInstanceNTSResponse(DescribeInstanceNTSResponse source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.StatusDesc != null) {
            this.StatusDesc = new String(source.StatusDesc);
        }
        if (source.Cpu != null) {
            this.Cpu = new Float(source.Cpu);
        }
        if (source.Memory != null) {
            this.Memory = new Float(source.Memory);
        }
        if (source.NodeCount != null) {
            this.NodeCount = new Long(source.NodeCount);
        }
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "StatusDesc", this.StatusDesc);
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "Memory", this.Memory);
        this.setParamSimple(map, prefix + "NodeCount", this.NodeCount);
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

