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

public class UploadSessionAttachmentResponse extends AbstractModel {

    /**
    * <p>会话产物 ID，随 ACP session/prompt 的 _meta[&quot;codebuddy.ai&quot;].artifactIds 下发；三种模式都会返回。</p>
    */
    @SerializedName("ArtifactId")
    @Expose
    private String ArtifactId;

    /**
    * <p>仅登记模式返回：COS 预签名上传地址。含签名凭据，禁止写日志或持久化。前端对该地址发 PUT，body 为文件本身。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UploadUrl")
    @Expose
    private String UploadUrl;

    /**
    * <p>仅登记模式返回：PUT 必须原样携带的请求头。当前只含 Content-Type；Content-Length 由浏览器自动生成，其值必须等于登记时的 FileSize。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UploadHeaders")
    @Expose
    private UploadHeader [] UploadHeaders;

    /**
    * <p>仅登记模式返回：UploadUrl 的失效时间，RFC3339 UTC，默认登记后 30 分钟。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UploadExpiredTime")
    @Expose
    private String UploadExpiredTime;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>会话产物 ID，随 ACP session/prompt 的 _meta[&quot;codebuddy.ai&quot;].artifactIds 下发；三种模式都会返回。</p> 
     * @return ArtifactId <p>会话产物 ID，随 ACP session/prompt 的 _meta[&quot;codebuddy.ai&quot;].artifactIds 下发；三种模式都会返回。</p>
     */
    public String getArtifactId() {
        return this.ArtifactId;
    }

    /**
     * Set <p>会话产物 ID，随 ACP session/prompt 的 _meta[&quot;codebuddy.ai&quot;].artifactIds 下发；三种模式都会返回。</p>
     * @param ArtifactId <p>会话产物 ID，随 ACP session/prompt 的 _meta[&quot;codebuddy.ai&quot;].artifactIds 下发；三种模式都会返回。</p>
     */
    public void setArtifactId(String ArtifactId) {
        this.ArtifactId = ArtifactId;
    }

    /**
     * Get <p>仅登记模式返回：COS 预签名上传地址。含签名凭据，禁止写日志或持久化。前端对该地址发 PUT，body 为文件本身。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UploadUrl <p>仅登记模式返回：COS 预签名上传地址。含签名凭据，禁止写日志或持久化。前端对该地址发 PUT，body 为文件本身。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUploadUrl() {
        return this.UploadUrl;
    }

    /**
     * Set <p>仅登记模式返回：COS 预签名上传地址。含签名凭据，禁止写日志或持久化。前端对该地址发 PUT，body 为文件本身。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UploadUrl <p>仅登记模式返回：COS 预签名上传地址。含签名凭据，禁止写日志或持久化。前端对该地址发 PUT，body 为文件本身。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUploadUrl(String UploadUrl) {
        this.UploadUrl = UploadUrl;
    }

    /**
     * Get <p>仅登记模式返回：PUT 必须原样携带的请求头。当前只含 Content-Type；Content-Length 由浏览器自动生成，其值必须等于登记时的 FileSize。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UploadHeaders <p>仅登记模式返回：PUT 必须原样携带的请求头。当前只含 Content-Type；Content-Length 由浏览器自动生成，其值必须等于登记时的 FileSize。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public UploadHeader [] getUploadHeaders() {
        return this.UploadHeaders;
    }

    /**
     * Set <p>仅登记模式返回：PUT 必须原样携带的请求头。当前只含 Content-Type；Content-Length 由浏览器自动生成，其值必须等于登记时的 FileSize。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UploadHeaders <p>仅登记模式返回：PUT 必须原样携带的请求头。当前只含 Content-Type；Content-Length 由浏览器自动生成，其值必须等于登记时的 FileSize。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUploadHeaders(UploadHeader [] UploadHeaders) {
        this.UploadHeaders = UploadHeaders;
    }

    /**
     * Get <p>仅登记模式返回：UploadUrl 的失效时间，RFC3339 UTC，默认登记后 30 分钟。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UploadExpiredTime <p>仅登记模式返回：UploadUrl 的失效时间，RFC3339 UTC，默认登记后 30 分钟。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUploadExpiredTime() {
        return this.UploadExpiredTime;
    }

    /**
     * Set <p>仅登记模式返回：UploadUrl 的失效时间，RFC3339 UTC，默认登记后 30 分钟。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UploadExpiredTime <p>仅登记模式返回：UploadUrl 的失效时间，RFC3339 UTC，默认登记后 30 分钟。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUploadExpiredTime(String UploadExpiredTime) {
        this.UploadExpiredTime = UploadExpiredTime;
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

    public UploadSessionAttachmentResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UploadSessionAttachmentResponse(UploadSessionAttachmentResponse source) {
        if (source.ArtifactId != null) {
            this.ArtifactId = new String(source.ArtifactId);
        }
        if (source.UploadUrl != null) {
            this.UploadUrl = new String(source.UploadUrl);
        }
        if (source.UploadHeaders != null) {
            this.UploadHeaders = new UploadHeader[source.UploadHeaders.length];
            for (int i = 0; i < source.UploadHeaders.length; i++) {
                this.UploadHeaders[i] = new UploadHeader(source.UploadHeaders[i]);
            }
        }
        if (source.UploadExpiredTime != null) {
            this.UploadExpiredTime = new String(source.UploadExpiredTime);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ArtifactId", this.ArtifactId);
        this.setParamSimple(map, prefix + "UploadUrl", this.UploadUrl);
        this.setParamArrayObj(map, prefix + "UploadHeaders.", this.UploadHeaders);
        this.setParamSimple(map, prefix + "UploadExpiredTime", this.UploadExpiredTime);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

