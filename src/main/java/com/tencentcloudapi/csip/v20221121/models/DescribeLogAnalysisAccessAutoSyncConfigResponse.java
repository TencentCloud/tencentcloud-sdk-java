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

public class DescribeLogAnalysisAccessAutoSyncConfigResponse extends AbstractModel {

    /**
    * <p>自动同步开关。true：开启；false：关闭</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>作为配置模板的源账号 AppId</p>
    */
    @SerializedName("SourceAppId")
    @Expose
    private Long SourceAppId;

    /**
    * <p>自动同步目标账号范围。ALL：全部集团成员账号；SPECIFIED：指定成员 + 新纳管账号自动纳入</p>
    */
    @SerializedName("AccountScope")
    @Expose
    private String AccountScope;

    /**
    * <p>同步模式。1：仅同步未配置的账号；2：全部覆盖</p>
    */
    @SerializedName("SyncMode")
    @Expose
    private Long SyncMode;

    /**
    * <p>是否同步存储语言配置</p>
    */
    @SerializedName("SyncStorageLanguage")
    @Expose
    private Boolean SyncStorageLanguage;

    /**
    * <p>显式指定的目标成员 AppId 列表（AccountScope=ALL 时可为空）</p>
    */
    @SerializedName("TargetAppIds")
    @Expose
    private Long [] TargetAppIds;

    /**
    * <p>策略最近更新时间</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>自动同步开关。true：开启；false：关闭</p> 
     * @return Enabled <p>自动同步开关。true：开启；false：关闭</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>自动同步开关。true：开启；false：关闭</p>
     * @param Enabled <p>自动同步开关。true：开启；false：关闭</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>作为配置模板的源账号 AppId</p> 
     * @return SourceAppId <p>作为配置模板的源账号 AppId</p>
     */
    public Long getSourceAppId() {
        return this.SourceAppId;
    }

    /**
     * Set <p>作为配置模板的源账号 AppId</p>
     * @param SourceAppId <p>作为配置模板的源账号 AppId</p>
     */
    public void setSourceAppId(Long SourceAppId) {
        this.SourceAppId = SourceAppId;
    }

    /**
     * Get <p>自动同步目标账号范围。ALL：全部集团成员账号；SPECIFIED：指定成员 + 新纳管账号自动纳入</p> 
     * @return AccountScope <p>自动同步目标账号范围。ALL：全部集团成员账号；SPECIFIED：指定成员 + 新纳管账号自动纳入</p>
     */
    public String getAccountScope() {
        return this.AccountScope;
    }

    /**
     * Set <p>自动同步目标账号范围。ALL：全部集团成员账号；SPECIFIED：指定成员 + 新纳管账号自动纳入</p>
     * @param AccountScope <p>自动同步目标账号范围。ALL：全部集团成员账号；SPECIFIED：指定成员 + 新纳管账号自动纳入</p>
     */
    public void setAccountScope(String AccountScope) {
        this.AccountScope = AccountScope;
    }

    /**
     * Get <p>同步模式。1：仅同步未配置的账号；2：全部覆盖</p> 
     * @return SyncMode <p>同步模式。1：仅同步未配置的账号；2：全部覆盖</p>
     */
    public Long getSyncMode() {
        return this.SyncMode;
    }

    /**
     * Set <p>同步模式。1：仅同步未配置的账号；2：全部覆盖</p>
     * @param SyncMode <p>同步模式。1：仅同步未配置的账号；2：全部覆盖</p>
     */
    public void setSyncMode(Long SyncMode) {
        this.SyncMode = SyncMode;
    }

    /**
     * Get <p>是否同步存储语言配置</p> 
     * @return SyncStorageLanguage <p>是否同步存储语言配置</p>
     */
    public Boolean getSyncStorageLanguage() {
        return this.SyncStorageLanguage;
    }

    /**
     * Set <p>是否同步存储语言配置</p>
     * @param SyncStorageLanguage <p>是否同步存储语言配置</p>
     */
    public void setSyncStorageLanguage(Boolean SyncStorageLanguage) {
        this.SyncStorageLanguage = SyncStorageLanguage;
    }

    /**
     * Get <p>显式指定的目标成员 AppId 列表（AccountScope=ALL 时可为空）</p> 
     * @return TargetAppIds <p>显式指定的目标成员 AppId 列表（AccountScope=ALL 时可为空）</p>
     */
    public Long [] getTargetAppIds() {
        return this.TargetAppIds;
    }

    /**
     * Set <p>显式指定的目标成员 AppId 列表（AccountScope=ALL 时可为空）</p>
     * @param TargetAppIds <p>显式指定的目标成员 AppId 列表（AccountScope=ALL 时可为空）</p>
     */
    public void setTargetAppIds(Long [] TargetAppIds) {
        this.TargetAppIds = TargetAppIds;
    }

    /**
     * Get <p>策略最近更新时间</p> 
     * @return UpdateTime <p>策略最近更新时间</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>策略最近更新时间</p>
     * @param UpdateTime <p>策略最近更新时间</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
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

    public DescribeLogAnalysisAccessAutoSyncConfigResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeLogAnalysisAccessAutoSyncConfigResponse(DescribeLogAnalysisAccessAutoSyncConfigResponse source) {
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.SourceAppId != null) {
            this.SourceAppId = new Long(source.SourceAppId);
        }
        if (source.AccountScope != null) {
            this.AccountScope = new String(source.AccountScope);
        }
        if (source.SyncMode != null) {
            this.SyncMode = new Long(source.SyncMode);
        }
        if (source.SyncStorageLanguage != null) {
            this.SyncStorageLanguage = new Boolean(source.SyncStorageLanguage);
        }
        if (source.TargetAppIds != null) {
            this.TargetAppIds = new Long[source.TargetAppIds.length];
            for (int i = 0; i < source.TargetAppIds.length; i++) {
                this.TargetAppIds[i] = new Long(source.TargetAppIds[i]);
            }
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "SourceAppId", this.SourceAppId);
        this.setParamSimple(map, prefix + "AccountScope", this.AccountScope);
        this.setParamSimple(map, prefix + "SyncMode", this.SyncMode);
        this.setParamSimple(map, prefix + "SyncStorageLanguage", this.SyncStorageLanguage);
        this.setParamArraySimple(map, prefix + "TargetAppIds.", this.TargetAppIds);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

