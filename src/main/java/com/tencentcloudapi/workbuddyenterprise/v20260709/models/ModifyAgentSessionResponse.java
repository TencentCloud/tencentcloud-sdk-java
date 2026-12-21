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

public class ModifyAgentSessionResponse extends AbstractModel {

    /**
    * 会话 ID
    */
    @SerializedName("SessionId")
    @Expose
    private String SessionId;

    /**
    * 修改后的会话名称（已去除首尾空白）；只改配置时回显会话当前名称
    */
    @SerializedName("SessionName")
    @Expose
    private String SessionName;

    /**
    * 本次请求的 SessionConfig 是否已被服务端处理；请求带了配置且处理成功时为 true，未携带配置时缺省
    */
    @SerializedName("SessionConfigProcessed")
    @Expose
    private Boolean SessionConfigProcessed;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 会话 ID 
     * @return SessionId 会话 ID
     */
    public String getSessionId() {
        return this.SessionId;
    }

    /**
     * Set 会话 ID
     * @param SessionId 会话 ID
     */
    public void setSessionId(String SessionId) {
        this.SessionId = SessionId;
    }

    /**
     * Get 修改后的会话名称（已去除首尾空白）；只改配置时回显会话当前名称 
     * @return SessionName 修改后的会话名称（已去除首尾空白）；只改配置时回显会话当前名称
     */
    public String getSessionName() {
        return this.SessionName;
    }

    /**
     * Set 修改后的会话名称（已去除首尾空白）；只改配置时回显会话当前名称
     * @param SessionName 修改后的会话名称（已去除首尾空白）；只改配置时回显会话当前名称
     */
    public void setSessionName(String SessionName) {
        this.SessionName = SessionName;
    }

    /**
     * Get 本次请求的 SessionConfig 是否已被服务端处理；请求带了配置且处理成功时为 true，未携带配置时缺省 
     * @return SessionConfigProcessed 本次请求的 SessionConfig 是否已被服务端处理；请求带了配置且处理成功时为 true，未携带配置时缺省
     */
    public Boolean getSessionConfigProcessed() {
        return this.SessionConfigProcessed;
    }

    /**
     * Set 本次请求的 SessionConfig 是否已被服务端处理；请求带了配置且处理成功时为 true，未携带配置时缺省
     * @param SessionConfigProcessed 本次请求的 SessionConfig 是否已被服务端处理；请求带了配置且处理成功时为 true，未携带配置时缺省
     */
    public void setSessionConfigProcessed(Boolean SessionConfigProcessed) {
        this.SessionConfigProcessed = SessionConfigProcessed;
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

    public ModifyAgentSessionResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAgentSessionResponse(ModifyAgentSessionResponse source) {
        if (source.SessionId != null) {
            this.SessionId = new String(source.SessionId);
        }
        if (source.SessionName != null) {
            this.SessionName = new String(source.SessionName);
        }
        if (source.SessionConfigProcessed != null) {
            this.SessionConfigProcessed = new Boolean(source.SessionConfigProcessed);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SessionId", this.SessionId);
        this.setParamSimple(map, prefix + "SessionName", this.SessionName);
        this.setParamSimple(map, prefix + "SessionConfigProcessed", this.SessionConfigProcessed);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

