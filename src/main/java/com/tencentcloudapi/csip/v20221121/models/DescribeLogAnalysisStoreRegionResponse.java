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

public class DescribeLogAnalysisStoreRegionResponse extends AbstractModel {

    /**
    * <p>存储地域</p>
    */
    @SerializedName("StoreRegion")
    @Expose
    private String StoreRegion;

    /**
    * <p>是否允许变更</p>
    */
    @SerializedName("AllowedChangeRegion")
    @Expose
    private Boolean AllowedChangeRegion;

    /**
    * <p>是否变更中</p>
    */
    @SerializedName("ChangePending")
    @Expose
    private Boolean ChangePending;

    /**
    * <p>下次允许变更时间</p>
    */
    @SerializedName("NextChangeTime")
    @Expose
    private String NextChangeTime;

    /**
    * <p>备份过期时间</p>
    */
    @SerializedName("BackupExpireTime")
    @Expose
    private String BackupExpireTime;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>存储地域</p> 
     * @return StoreRegion <p>存储地域</p>
     */
    public String getStoreRegion() {
        return this.StoreRegion;
    }

    /**
     * Set <p>存储地域</p>
     * @param StoreRegion <p>存储地域</p>
     */
    public void setStoreRegion(String StoreRegion) {
        this.StoreRegion = StoreRegion;
    }

    /**
     * Get <p>是否允许变更</p> 
     * @return AllowedChangeRegion <p>是否允许变更</p>
     */
    public Boolean getAllowedChangeRegion() {
        return this.AllowedChangeRegion;
    }

    /**
     * Set <p>是否允许变更</p>
     * @param AllowedChangeRegion <p>是否允许变更</p>
     */
    public void setAllowedChangeRegion(Boolean AllowedChangeRegion) {
        this.AllowedChangeRegion = AllowedChangeRegion;
    }

    /**
     * Get <p>是否变更中</p> 
     * @return ChangePending <p>是否变更中</p>
     */
    public Boolean getChangePending() {
        return this.ChangePending;
    }

    /**
     * Set <p>是否变更中</p>
     * @param ChangePending <p>是否变更中</p>
     */
    public void setChangePending(Boolean ChangePending) {
        this.ChangePending = ChangePending;
    }

    /**
     * Get <p>下次允许变更时间</p> 
     * @return NextChangeTime <p>下次允许变更时间</p>
     */
    public String getNextChangeTime() {
        return this.NextChangeTime;
    }

    /**
     * Set <p>下次允许变更时间</p>
     * @param NextChangeTime <p>下次允许变更时间</p>
     */
    public void setNextChangeTime(String NextChangeTime) {
        this.NextChangeTime = NextChangeTime;
    }

    /**
     * Get <p>备份过期时间</p> 
     * @return BackupExpireTime <p>备份过期时间</p>
     */
    public String getBackupExpireTime() {
        return this.BackupExpireTime;
    }

    /**
     * Set <p>备份过期时间</p>
     * @param BackupExpireTime <p>备份过期时间</p>
     */
    public void setBackupExpireTime(String BackupExpireTime) {
        this.BackupExpireTime = BackupExpireTime;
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

    public DescribeLogAnalysisStoreRegionResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeLogAnalysisStoreRegionResponse(DescribeLogAnalysisStoreRegionResponse source) {
        if (source.StoreRegion != null) {
            this.StoreRegion = new String(source.StoreRegion);
        }
        if (source.AllowedChangeRegion != null) {
            this.AllowedChangeRegion = new Boolean(source.AllowedChangeRegion);
        }
        if (source.ChangePending != null) {
            this.ChangePending = new Boolean(source.ChangePending);
        }
        if (source.NextChangeTime != null) {
            this.NextChangeTime = new String(source.NextChangeTime);
        }
        if (source.BackupExpireTime != null) {
            this.BackupExpireTime = new String(source.BackupExpireTime);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "StoreRegion", this.StoreRegion);
        this.setParamSimple(map, prefix + "AllowedChangeRegion", this.AllowedChangeRegion);
        this.setParamSimple(map, prefix + "ChangePending", this.ChangePending);
        this.setParamSimple(map, prefix + "NextChangeTime", this.NextChangeTime);
        this.setParamSimple(map, prefix + "BackupExpireTime", this.BackupExpireTime);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

