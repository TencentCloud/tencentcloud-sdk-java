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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribePlatformMiddlewareTokenResponse extends AbstractModel {

    /**
    * <p>腾讯云 COS 桶。</p>
    */
    @SerializedName("Bucket")
    @Expose
    private String Bucket;

    /**
    * <p>腾讯云 COS 地域。</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>实际上传路径，调用ModifyPlatformMiddleware时传入。</p>
    */
    @SerializedName("SourceKey")
    @Expose
    private String SourceKey;

    /**
    * <p>腾讯云 COS 桶临时密钥ID。</p>
    */
    @SerializedName("TmpSecretId")
    @Expose
    private String TmpSecretId;

    /**
    * <p>腾讯云 COS 桶临时密钥Key。</p>
    */
    @SerializedName("TmpSecretKey")
    @Expose
    private String TmpSecretKey;

    /**
    * <p>腾讯云 COS Token。</p>
    */
    @SerializedName("SessionToken")
    @Expose
    private String SessionToken;

    /**
    * <p>临时秘钥过期时间戳。</p><p>单位：秒</p>
    */
    @SerializedName("ExpiredTime")
    @Expose
    private Long ExpiredTime;

    /**
    * <p>可上传最大文件大小。</p><p>单位：字节</p>
    */
    @SerializedName("MaxFileSizeBytes")
    @Expose
    private Long MaxFileSizeBytes;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>腾讯云 COS 桶。</p> 
     * @return Bucket <p>腾讯云 COS 桶。</p>
     */
    public String getBucket() {
        return this.Bucket;
    }

    /**
     * Set <p>腾讯云 COS 桶。</p>
     * @param Bucket <p>腾讯云 COS 桶。</p>
     */
    public void setBucket(String Bucket) {
        this.Bucket = Bucket;
    }

    /**
     * Get <p>腾讯云 COS 地域。</p> 
     * @return Region <p>腾讯云 COS 地域。</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>腾讯云 COS 地域。</p>
     * @param Region <p>腾讯云 COS 地域。</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>实际上传路径，调用ModifyPlatformMiddleware时传入。</p> 
     * @return SourceKey <p>实际上传路径，调用ModifyPlatformMiddleware时传入。</p>
     */
    public String getSourceKey() {
        return this.SourceKey;
    }

    /**
     * Set <p>实际上传路径，调用ModifyPlatformMiddleware时传入。</p>
     * @param SourceKey <p>实际上传路径，调用ModifyPlatformMiddleware时传入。</p>
     */
    public void setSourceKey(String SourceKey) {
        this.SourceKey = SourceKey;
    }

    /**
     * Get <p>腾讯云 COS 桶临时密钥ID。</p> 
     * @return TmpSecretId <p>腾讯云 COS 桶临时密钥ID。</p>
     */
    public String getTmpSecretId() {
        return this.TmpSecretId;
    }

    /**
     * Set <p>腾讯云 COS 桶临时密钥ID。</p>
     * @param TmpSecretId <p>腾讯云 COS 桶临时密钥ID。</p>
     */
    public void setTmpSecretId(String TmpSecretId) {
        this.TmpSecretId = TmpSecretId;
    }

    /**
     * Get <p>腾讯云 COS 桶临时密钥Key。</p> 
     * @return TmpSecretKey <p>腾讯云 COS 桶临时密钥Key。</p>
     */
    public String getTmpSecretKey() {
        return this.TmpSecretKey;
    }

    /**
     * Set <p>腾讯云 COS 桶临时密钥Key。</p>
     * @param TmpSecretKey <p>腾讯云 COS 桶临时密钥Key。</p>
     */
    public void setTmpSecretKey(String TmpSecretKey) {
        this.TmpSecretKey = TmpSecretKey;
    }

    /**
     * Get <p>腾讯云 COS Token。</p> 
     * @return SessionToken <p>腾讯云 COS Token。</p>
     */
    public String getSessionToken() {
        return this.SessionToken;
    }

    /**
     * Set <p>腾讯云 COS Token。</p>
     * @param SessionToken <p>腾讯云 COS Token。</p>
     */
    public void setSessionToken(String SessionToken) {
        this.SessionToken = SessionToken;
    }

    /**
     * Get <p>临时秘钥过期时间戳。</p><p>单位：秒</p> 
     * @return ExpiredTime <p>临时秘钥过期时间戳。</p><p>单位：秒</p>
     */
    public Long getExpiredTime() {
        return this.ExpiredTime;
    }

    /**
     * Set <p>临时秘钥过期时间戳。</p><p>单位：秒</p>
     * @param ExpiredTime <p>临时秘钥过期时间戳。</p><p>单位：秒</p>
     */
    public void setExpiredTime(Long ExpiredTime) {
        this.ExpiredTime = ExpiredTime;
    }

    /**
     * Get <p>可上传最大文件大小。</p><p>单位：字节</p> 
     * @return MaxFileSizeBytes <p>可上传最大文件大小。</p><p>单位：字节</p>
     */
    public Long getMaxFileSizeBytes() {
        return this.MaxFileSizeBytes;
    }

    /**
     * Set <p>可上传最大文件大小。</p><p>单位：字节</p>
     * @param MaxFileSizeBytes <p>可上传最大文件大小。</p><p>单位：字节</p>
     */
    public void setMaxFileSizeBytes(Long MaxFileSizeBytes) {
        this.MaxFileSizeBytes = MaxFileSizeBytes;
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

    public DescribePlatformMiddlewareTokenResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribePlatformMiddlewareTokenResponse(DescribePlatformMiddlewareTokenResponse source) {
        if (source.Bucket != null) {
            this.Bucket = new String(source.Bucket);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.SourceKey != null) {
            this.SourceKey = new String(source.SourceKey);
        }
        if (source.TmpSecretId != null) {
            this.TmpSecretId = new String(source.TmpSecretId);
        }
        if (source.TmpSecretKey != null) {
            this.TmpSecretKey = new String(source.TmpSecretKey);
        }
        if (source.SessionToken != null) {
            this.SessionToken = new String(source.SessionToken);
        }
        if (source.ExpiredTime != null) {
            this.ExpiredTime = new Long(source.ExpiredTime);
        }
        if (source.MaxFileSizeBytes != null) {
            this.MaxFileSizeBytes = new Long(source.MaxFileSizeBytes);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Bucket", this.Bucket);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "SourceKey", this.SourceKey);
        this.setParamSimple(map, prefix + "TmpSecretId", this.TmpSecretId);
        this.setParamSimple(map, prefix + "TmpSecretKey", this.TmpSecretKey);
        this.setParamSimple(map, prefix + "SessionToken", this.SessionToken);
        this.setParamSimple(map, prefix + "ExpiredTime", this.ExpiredTime);
        this.setParamSimple(map, prefix + "MaxFileSizeBytes", this.MaxFileSizeBytes);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

