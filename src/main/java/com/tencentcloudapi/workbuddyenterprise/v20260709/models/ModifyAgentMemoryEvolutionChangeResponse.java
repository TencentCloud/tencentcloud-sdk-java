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

public class ModifyAgentMemoryEvolutionChangeResponse extends AbstractModel {

    /**
    * 修正后的该条变更
    */
    @SerializedName("Change")
    @Expose
    private MemoryEvolutionChange Change;

    /**
    * 修正后这一轮仍未确认的冲突组数
    */
    @SerializedName("UnconfirmedConflictGroupCount")
    @Expose
    private Long UnconfirmedConflictGroupCount;

    /**
    * 修正后这一轮被单条驳回的变更数
    */
    @SerializedName("RejectedChangeCount")
    @Expose
    private Long RejectedChangeCount;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 修正后的该条变更 
     * @return Change 修正后的该条变更
     */
    public MemoryEvolutionChange getChange() {
        return this.Change;
    }

    /**
     * Set 修正后的该条变更
     * @param Change 修正后的该条变更
     */
    public void setChange(MemoryEvolutionChange Change) {
        this.Change = Change;
    }

    /**
     * Get 修正后这一轮仍未确认的冲突组数 
     * @return UnconfirmedConflictGroupCount 修正后这一轮仍未确认的冲突组数
     */
    public Long getUnconfirmedConflictGroupCount() {
        return this.UnconfirmedConflictGroupCount;
    }

    /**
     * Set 修正后这一轮仍未确认的冲突组数
     * @param UnconfirmedConflictGroupCount 修正后这一轮仍未确认的冲突组数
     */
    public void setUnconfirmedConflictGroupCount(Long UnconfirmedConflictGroupCount) {
        this.UnconfirmedConflictGroupCount = UnconfirmedConflictGroupCount;
    }

    /**
     * Get 修正后这一轮被单条驳回的变更数 
     * @return RejectedChangeCount 修正后这一轮被单条驳回的变更数
     */
    public Long getRejectedChangeCount() {
        return this.RejectedChangeCount;
    }

    /**
     * Set 修正后这一轮被单条驳回的变更数
     * @param RejectedChangeCount 修正后这一轮被单条驳回的变更数
     */
    public void setRejectedChangeCount(Long RejectedChangeCount) {
        this.RejectedChangeCount = RejectedChangeCount;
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

    public ModifyAgentMemoryEvolutionChangeResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAgentMemoryEvolutionChangeResponse(ModifyAgentMemoryEvolutionChangeResponse source) {
        if (source.Change != null) {
            this.Change = new MemoryEvolutionChange(source.Change);
        }
        if (source.UnconfirmedConflictGroupCount != null) {
            this.UnconfirmedConflictGroupCount = new Long(source.UnconfirmedConflictGroupCount);
        }
        if (source.RejectedChangeCount != null) {
            this.RejectedChangeCount = new Long(source.RejectedChangeCount);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Change.", this.Change);
        this.setParamSimple(map, prefix + "UnconfirmedConflictGroupCount", this.UnconfirmedConflictGroupCount);
        this.setParamSimple(map, prefix + "RejectedChangeCount", this.RejectedChangeCount);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

