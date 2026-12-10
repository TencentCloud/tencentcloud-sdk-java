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

public class CreateAgentMemoryEditResponse extends AbstractModel {

    /**
    * <p>回显</p>
    */
    @SerializedName("Scope")
    @Expose
    private String Scope;

    /**
    * <p>受理状态：通常 QUEUED；Scope=USER 且本人尚无记忆时为 NO_CHANGE；提交平台失败为 FAILED</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Status=FAILED 时的失败原因</p>
    */
    @SerializedName("FailureReason")
    @Expose
    private String FailureReason;

    /**
    * <p>创建时间（RFC3339，UTC）</p>
    */
    @SerializedName("CreatedTime")
    @Expose
    private String CreatedTime;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>回显</p> 
     * @return Scope <p>回显</p>
     */
    public String getScope() {
        return this.Scope;
    }

    /**
     * Set <p>回显</p>
     * @param Scope <p>回显</p>
     */
    public void setScope(String Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>受理状态：通常 QUEUED；Scope=USER 且本人尚无记忆时为 NO_CHANGE；提交平台失败为 FAILED</p> 
     * @return Status <p>受理状态：通常 QUEUED；Scope=USER 且本人尚无记忆时为 NO_CHANGE；提交平台失败为 FAILED</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>受理状态：通常 QUEUED；Scope=USER 且本人尚无记忆时为 NO_CHANGE；提交平台失败为 FAILED</p>
     * @param Status <p>受理状态：通常 QUEUED；Scope=USER 且本人尚无记忆时为 NO_CHANGE；提交平台失败为 FAILED</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Status=FAILED 时的失败原因</p> 
     * @return FailureReason <p>Status=FAILED 时的失败原因</p>
     */
    public String getFailureReason() {
        return this.FailureReason;
    }

    /**
     * Set <p>Status=FAILED 时的失败原因</p>
     * @param FailureReason <p>Status=FAILED 时的失败原因</p>
     */
    public void setFailureReason(String FailureReason) {
        this.FailureReason = FailureReason;
    }

    /**
     * Get <p>创建时间（RFC3339，UTC）</p> 
     * @return CreatedTime <p>创建时间（RFC3339，UTC）</p>
     */
    public String getCreatedTime() {
        return this.CreatedTime;
    }

    /**
     * Set <p>创建时间（RFC3339，UTC）</p>
     * @param CreatedTime <p>创建时间（RFC3339，UTC）</p>
     */
    public void setCreatedTime(String CreatedTime) {
        this.CreatedTime = CreatedTime;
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

    public CreateAgentMemoryEditResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAgentMemoryEditResponse(CreateAgentMemoryEditResponse source) {
        if (source.Scope != null) {
            this.Scope = new String(source.Scope);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.FailureReason != null) {
            this.FailureReason = new String(source.FailureReason);
        }
        if (source.CreatedTime != null) {
            this.CreatedTime = new String(source.CreatedTime);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Scope", this.Scope);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "FailureReason", this.FailureReason);
        this.setParamSimple(map, prefix + "CreatedTime", this.CreatedTime);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

