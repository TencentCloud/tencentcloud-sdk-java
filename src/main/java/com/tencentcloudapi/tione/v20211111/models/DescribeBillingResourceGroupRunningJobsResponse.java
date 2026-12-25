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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeBillingResourceGroupRunningJobsResponse extends AbstractModel {

    /**
    * <p>资源组运行中的任务信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ResourceGroupRunningJobInfos")
    @Expose
    private ResourceGroupRunningJobInfo [] ResourceGroupRunningJobInfos;

    /**
    * <p>资源组中调度的任务信息</p>
    */
    @SerializedName("ResourceGroupJobInfos")
    @Expose
    private ResourceGroupJobInfo [] ResourceGroupJobInfos;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>资源组运行中的任务信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ResourceGroupRunningJobInfos <p>资源组运行中的任务信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ResourceGroupRunningJobInfo [] getResourceGroupRunningJobInfos() {
        return this.ResourceGroupRunningJobInfos;
    }

    /**
     * Set <p>资源组运行中的任务信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ResourceGroupRunningJobInfos <p>资源组运行中的任务信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResourceGroupRunningJobInfos(ResourceGroupRunningJobInfo [] ResourceGroupRunningJobInfos) {
        this.ResourceGroupRunningJobInfos = ResourceGroupRunningJobInfos;
    }

    /**
     * Get <p>资源组中调度的任务信息</p> 
     * @return ResourceGroupJobInfos <p>资源组中调度的任务信息</p>
     */
    public ResourceGroupJobInfo [] getResourceGroupJobInfos() {
        return this.ResourceGroupJobInfos;
    }

    /**
     * Set <p>资源组中调度的任务信息</p>
     * @param ResourceGroupJobInfos <p>资源组中调度的任务信息</p>
     */
    public void setResourceGroupJobInfos(ResourceGroupJobInfo [] ResourceGroupJobInfos) {
        this.ResourceGroupJobInfos = ResourceGroupJobInfos;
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

    public DescribeBillingResourceGroupRunningJobsResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeBillingResourceGroupRunningJobsResponse(DescribeBillingResourceGroupRunningJobsResponse source) {
        if (source.ResourceGroupRunningJobInfos != null) {
            this.ResourceGroupRunningJobInfos = new ResourceGroupRunningJobInfo[source.ResourceGroupRunningJobInfos.length];
            for (int i = 0; i < source.ResourceGroupRunningJobInfos.length; i++) {
                this.ResourceGroupRunningJobInfos[i] = new ResourceGroupRunningJobInfo(source.ResourceGroupRunningJobInfos[i]);
            }
        }
        if (source.ResourceGroupJobInfos != null) {
            this.ResourceGroupJobInfos = new ResourceGroupJobInfo[source.ResourceGroupJobInfos.length];
            for (int i = 0; i < source.ResourceGroupJobInfos.length; i++) {
                this.ResourceGroupJobInfos[i] = new ResourceGroupJobInfo(source.ResourceGroupJobInfos[i]);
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
        this.setParamArrayObj(map, prefix + "ResourceGroupRunningJobInfos.", this.ResourceGroupRunningJobInfos);
        this.setParamArrayObj(map, prefix + "ResourceGroupJobInfos.", this.ResourceGroupJobInfos);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

