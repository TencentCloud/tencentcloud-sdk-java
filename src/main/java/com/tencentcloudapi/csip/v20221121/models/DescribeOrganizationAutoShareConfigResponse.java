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

public class DescribeOrganizationAutoShareConfigResponse extends AbstractModel {

    /**
    * 自动共享开关。true 表示已开启自动共享，false 表示未开启。未保存过配置时返回 false。
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * 作为共享来源的订单账号 AppID。未保存过配置时返回当前账号的 AppID。
    */
    @SerializedName("OwnerAppID")
    @Expose
    private Long OwnerAppID;

    /**
    * 已保存的订单账号失效原因，空字符串表示正常或未保存过配置。
枚举值：
OWNER_LEFT_ORGANIZATION：订单账号已退出集团
OWNER_NOT_ADMIN：订单账号仍在集团内但不再是管理员或委派管理员
补充说明：失效期间自动共享暂停执行，原配置照常回显，需重新选择订单账号后保存。
    */
    @SerializedName("OwnerInvalidReason")
    @Expose
    private String OwnerInvalidReason;

    /**
    * 订单账号是否可管理全部集团成员。true 表示可管理全部成员，false 表示订单账号仅管理部分成员或已失效。
补充说明：OwnerInvalidReason 为空且本字段为 false 时，订单账号仅管理部分成员，自动共享仍按其管理范围执行，但再次保存前需重新选择可管理全部集团成员的订单账号。
    */
    @SerializedName("OwnerManageAllMembers")
    @Expose
    private Boolean OwnerManageAllMembers;

    /**
    * 自动共享的账号范围
枚举值：
ALL：全部集团账号
ADMIN：管理员和委派管理员
补充说明：未保存过配置时返回空字符串。
    */
    @SerializedName("AccountScope")
    @Expose
    private String AccountScope;

    /**
    * 统一共享计费模块的自动共享配置，按模块枚举值升序返回，共 8 个，不包含 COS 审计。Enabled 区分该模块是否已开启自动共享。COS 审计共享请通过 ModifyCosAuditMonitorAccount 接口维护。
    */
    @SerializedName("ModuleList")
    @Expose
    private AutoShareModule [] ModuleList;

    /**
    * 可作为共享来源订单账号的账号信息列表，取当前集团管理员和委派管理员中，当前账号自身或其管理范围内的账号。仅管理部分成员的委派管理员同样返回，通过 ManageAllMembers 区分，该类账号不能作为订单账号保存。已保存的订单账号不在列表中时，需从列表中重新选择订单账号后保存。
    */
    @SerializedName("OwnerAccountList")
    @Expose
    private AutoShareOwnerAccount [] OwnerAccountList;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 自动共享开关。true 表示已开启自动共享，false 表示未开启。未保存过配置时返回 false。 
     * @return Enabled 自动共享开关。true 表示已开启自动共享，false 表示未开启。未保存过配置时返回 false。
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set 自动共享开关。true 表示已开启自动共享，false 表示未开启。未保存过配置时返回 false。
     * @param Enabled 自动共享开关。true 表示已开启自动共享，false 表示未开启。未保存过配置时返回 false。
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get 作为共享来源的订单账号 AppID。未保存过配置时返回当前账号的 AppID。 
     * @return OwnerAppID 作为共享来源的订单账号 AppID。未保存过配置时返回当前账号的 AppID。
     */
    public Long getOwnerAppID() {
        return this.OwnerAppID;
    }

    /**
     * Set 作为共享来源的订单账号 AppID。未保存过配置时返回当前账号的 AppID。
     * @param OwnerAppID 作为共享来源的订单账号 AppID。未保存过配置时返回当前账号的 AppID。
     */
    public void setOwnerAppID(Long OwnerAppID) {
        this.OwnerAppID = OwnerAppID;
    }

    /**
     * Get 已保存的订单账号失效原因，空字符串表示正常或未保存过配置。
枚举值：
OWNER_LEFT_ORGANIZATION：订单账号已退出集团
OWNER_NOT_ADMIN：订单账号仍在集团内但不再是管理员或委派管理员
补充说明：失效期间自动共享暂停执行，原配置照常回显，需重新选择订单账号后保存。 
     * @return OwnerInvalidReason 已保存的订单账号失效原因，空字符串表示正常或未保存过配置。
枚举值：
OWNER_LEFT_ORGANIZATION：订单账号已退出集团
OWNER_NOT_ADMIN：订单账号仍在集团内但不再是管理员或委派管理员
补充说明：失效期间自动共享暂停执行，原配置照常回显，需重新选择订单账号后保存。
     */
    public String getOwnerInvalidReason() {
        return this.OwnerInvalidReason;
    }

    /**
     * Set 已保存的订单账号失效原因，空字符串表示正常或未保存过配置。
枚举值：
OWNER_LEFT_ORGANIZATION：订单账号已退出集团
OWNER_NOT_ADMIN：订单账号仍在集团内但不再是管理员或委派管理员
补充说明：失效期间自动共享暂停执行，原配置照常回显，需重新选择订单账号后保存。
     * @param OwnerInvalidReason 已保存的订单账号失效原因，空字符串表示正常或未保存过配置。
枚举值：
OWNER_LEFT_ORGANIZATION：订单账号已退出集团
OWNER_NOT_ADMIN：订单账号仍在集团内但不再是管理员或委派管理员
补充说明：失效期间自动共享暂停执行，原配置照常回显，需重新选择订单账号后保存。
     */
    public void setOwnerInvalidReason(String OwnerInvalidReason) {
        this.OwnerInvalidReason = OwnerInvalidReason;
    }

    /**
     * Get 订单账号是否可管理全部集团成员。true 表示可管理全部成员，false 表示订单账号仅管理部分成员或已失效。
补充说明：OwnerInvalidReason 为空且本字段为 false 时，订单账号仅管理部分成员，自动共享仍按其管理范围执行，但再次保存前需重新选择可管理全部集团成员的订单账号。 
     * @return OwnerManageAllMembers 订单账号是否可管理全部集团成员。true 表示可管理全部成员，false 表示订单账号仅管理部分成员或已失效。
补充说明：OwnerInvalidReason 为空且本字段为 false 时，订单账号仅管理部分成员，自动共享仍按其管理范围执行，但再次保存前需重新选择可管理全部集团成员的订单账号。
     */
    public Boolean getOwnerManageAllMembers() {
        return this.OwnerManageAllMembers;
    }

    /**
     * Set 订单账号是否可管理全部集团成员。true 表示可管理全部成员，false 表示订单账号仅管理部分成员或已失效。
补充说明：OwnerInvalidReason 为空且本字段为 false 时，订单账号仅管理部分成员，自动共享仍按其管理范围执行，但再次保存前需重新选择可管理全部集团成员的订单账号。
     * @param OwnerManageAllMembers 订单账号是否可管理全部集团成员。true 表示可管理全部成员，false 表示订单账号仅管理部分成员或已失效。
补充说明：OwnerInvalidReason 为空且本字段为 false 时，订单账号仅管理部分成员，自动共享仍按其管理范围执行，但再次保存前需重新选择可管理全部集团成员的订单账号。
     */
    public void setOwnerManageAllMembers(Boolean OwnerManageAllMembers) {
        this.OwnerManageAllMembers = OwnerManageAllMembers;
    }

    /**
     * Get 自动共享的账号范围
枚举值：
ALL：全部集团账号
ADMIN：管理员和委派管理员
补充说明：未保存过配置时返回空字符串。 
     * @return AccountScope 自动共享的账号范围
枚举值：
ALL：全部集团账号
ADMIN：管理员和委派管理员
补充说明：未保存过配置时返回空字符串。
     */
    public String getAccountScope() {
        return this.AccountScope;
    }

    /**
     * Set 自动共享的账号范围
枚举值：
ALL：全部集团账号
ADMIN：管理员和委派管理员
补充说明：未保存过配置时返回空字符串。
     * @param AccountScope 自动共享的账号范围
枚举值：
ALL：全部集团账号
ADMIN：管理员和委派管理员
补充说明：未保存过配置时返回空字符串。
     */
    public void setAccountScope(String AccountScope) {
        this.AccountScope = AccountScope;
    }

    /**
     * Get 统一共享计费模块的自动共享配置，按模块枚举值升序返回，共 8 个，不包含 COS 审计。Enabled 区分该模块是否已开启自动共享。COS 审计共享请通过 ModifyCosAuditMonitorAccount 接口维护。 
     * @return ModuleList 统一共享计费模块的自动共享配置，按模块枚举值升序返回，共 8 个，不包含 COS 审计。Enabled 区分该模块是否已开启自动共享。COS 审计共享请通过 ModifyCosAuditMonitorAccount 接口维护。
     */
    public AutoShareModule [] getModuleList() {
        return this.ModuleList;
    }

    /**
     * Set 统一共享计费模块的自动共享配置，按模块枚举值升序返回，共 8 个，不包含 COS 审计。Enabled 区分该模块是否已开启自动共享。COS 审计共享请通过 ModifyCosAuditMonitorAccount 接口维护。
     * @param ModuleList 统一共享计费模块的自动共享配置，按模块枚举值升序返回，共 8 个，不包含 COS 审计。Enabled 区分该模块是否已开启自动共享。COS 审计共享请通过 ModifyCosAuditMonitorAccount 接口维护。
     */
    public void setModuleList(AutoShareModule [] ModuleList) {
        this.ModuleList = ModuleList;
    }

    /**
     * Get 可作为共享来源订单账号的账号信息列表，取当前集团管理员和委派管理员中，当前账号自身或其管理范围内的账号。仅管理部分成员的委派管理员同样返回，通过 ManageAllMembers 区分，该类账号不能作为订单账号保存。已保存的订单账号不在列表中时，需从列表中重新选择订单账号后保存。 
     * @return OwnerAccountList 可作为共享来源订单账号的账号信息列表，取当前集团管理员和委派管理员中，当前账号自身或其管理范围内的账号。仅管理部分成员的委派管理员同样返回，通过 ManageAllMembers 区分，该类账号不能作为订单账号保存。已保存的订单账号不在列表中时，需从列表中重新选择订单账号后保存。
     */
    public AutoShareOwnerAccount [] getOwnerAccountList() {
        return this.OwnerAccountList;
    }

    /**
     * Set 可作为共享来源订单账号的账号信息列表，取当前集团管理员和委派管理员中，当前账号自身或其管理范围内的账号。仅管理部分成员的委派管理员同样返回，通过 ManageAllMembers 区分，该类账号不能作为订单账号保存。已保存的订单账号不在列表中时，需从列表中重新选择订单账号后保存。
     * @param OwnerAccountList 可作为共享来源订单账号的账号信息列表，取当前集团管理员和委派管理员中，当前账号自身或其管理范围内的账号。仅管理部分成员的委派管理员同样返回，通过 ManageAllMembers 区分，该类账号不能作为订单账号保存。已保存的订单账号不在列表中时，需从列表中重新选择订单账号后保存。
     */
    public void setOwnerAccountList(AutoShareOwnerAccount [] OwnerAccountList) {
        this.OwnerAccountList = OwnerAccountList;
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

    public DescribeOrganizationAutoShareConfigResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeOrganizationAutoShareConfigResponse(DescribeOrganizationAutoShareConfigResponse source) {
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.OwnerAppID != null) {
            this.OwnerAppID = new Long(source.OwnerAppID);
        }
        if (source.OwnerInvalidReason != null) {
            this.OwnerInvalidReason = new String(source.OwnerInvalidReason);
        }
        if (source.OwnerManageAllMembers != null) {
            this.OwnerManageAllMembers = new Boolean(source.OwnerManageAllMembers);
        }
        if (source.AccountScope != null) {
            this.AccountScope = new String(source.AccountScope);
        }
        if (source.ModuleList != null) {
            this.ModuleList = new AutoShareModule[source.ModuleList.length];
            for (int i = 0; i < source.ModuleList.length; i++) {
                this.ModuleList[i] = new AutoShareModule(source.ModuleList[i]);
            }
        }
        if (source.OwnerAccountList != null) {
            this.OwnerAccountList = new AutoShareOwnerAccount[source.OwnerAccountList.length];
            for (int i = 0; i < source.OwnerAccountList.length; i++) {
                this.OwnerAccountList[i] = new AutoShareOwnerAccount(source.OwnerAccountList[i]);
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
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "OwnerAppID", this.OwnerAppID);
        this.setParamSimple(map, prefix + "OwnerInvalidReason", this.OwnerInvalidReason);
        this.setParamSimple(map, prefix + "OwnerManageAllMembers", this.OwnerManageAllMembers);
        this.setParamSimple(map, prefix + "AccountScope", this.AccountScope);
        this.setParamArrayObj(map, prefix + "ModuleList.", this.ModuleList);
        this.setParamArrayObj(map, prefix + "OwnerAccountList.", this.OwnerAccountList);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

