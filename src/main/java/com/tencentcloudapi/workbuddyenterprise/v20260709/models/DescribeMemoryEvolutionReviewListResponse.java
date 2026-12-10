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
package com.tencentcloudapi.workbuddyenterprise.v20260709.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeMemoryEvolutionReviewListResponse extends AbstractModel {

    /**
    * 满足过滤条件的总数
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * 待审中 48 小时内到期的数量
    */
    @SerializedName("ExpiringSoonCount")
    @Expose
    private Long ExpiringSoonCount;

    /**
    * 待办列表（分页后），最近创建的在前；空为 []
    */
    @SerializedName("ReviewSet")
    @Expose
    private MemoryEvolutionTodo [] ReviewSet;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 满足过滤条件的总数 
     * @return TotalCount 满足过滤条件的总数
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set 满足过滤条件的总数
     * @param TotalCount 满足过滤条件的总数
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get 待审中 48 小时内到期的数量 
     * @return ExpiringSoonCount 待审中 48 小时内到期的数量
     */
    public Long getExpiringSoonCount() {
        return this.ExpiringSoonCount;
    }

    /**
     * Set 待审中 48 小时内到期的数量
     * @param ExpiringSoonCount 待审中 48 小时内到期的数量
     */
    public void setExpiringSoonCount(Long ExpiringSoonCount) {
        this.ExpiringSoonCount = ExpiringSoonCount;
    }

    /**
     * Get 待办列表（分页后），最近创建的在前；空为 [] 
     * @return ReviewSet 待办列表（分页后），最近创建的在前；空为 []
     */
    public MemoryEvolutionTodo [] getReviewSet() {
        return this.ReviewSet;
    }

    /**
     * Set 待办列表（分页后），最近创建的在前；空为 []
     * @param ReviewSet 待办列表（分页后），最近创建的在前；空为 []
     */
    public void setReviewSet(MemoryEvolutionTodo [] ReviewSet) {
        this.ReviewSet = ReviewSet;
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

    public DescribeMemoryEvolutionReviewListResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeMemoryEvolutionReviewListResponse(DescribeMemoryEvolutionReviewListResponse source) {
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.ExpiringSoonCount != null) {
            this.ExpiringSoonCount = new Long(source.ExpiringSoonCount);
        }
        if (source.ReviewSet != null) {
            this.ReviewSet = new MemoryEvolutionTodo[source.ReviewSet.length];
            for (int i = 0; i < source.ReviewSet.length; i++) {
                this.ReviewSet[i] = new MemoryEvolutionTodo(source.ReviewSet[i]);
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
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "ExpiringSoonCount", this.ExpiringSoonCount);
        this.setParamArrayObj(map, prefix + "ReviewSet.", this.ReviewSet);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

