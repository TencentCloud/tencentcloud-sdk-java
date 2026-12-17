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
package com.tencentcloudapi.cfs.v20190719.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateCfsRuleRequest extends AbstractModel {

    /**
    * <p>权限组 ID，可通过<a href="https://cloud.tencent.com/document/api/582/38157">DescribeCfsPGroups接口</a>获取</p>
    */
    @SerializedName("PGroupId")
    @Expose
    private String PGroupId;

    /**
    * <p>规则 ID，可通过<a href="https://cloud.tencent.com/document/api/582/38156">DescribeCfsRules</a>接口获取</p>
    */
    @SerializedName("RuleId")
    @Expose
    private String RuleId;

    /**
    * <p>可以填写单个 IP 或者单个网段，例如 10.1.10.11 或者 10.10.1.0/24。默认来访地址为*表示允许所有。同时需要注意，此处需填写 CVM 的内网 IP。</p>
    */
    @SerializedName("AuthClientIp")
    @Expose
    private String AuthClientIp;

    /**
    * <p>读写权限, 值为RO、RW；其中 RO 为只读，RW 为读写，不填默认为只读</p>
    */
    @SerializedName("RWPermission")
    @Expose
    private String RWPermission;

    /**
    * <p>用户权限，值为all_squash、no_all_squash、root_squash、no_root_squash，默认值为root_squash<br>all_squash：所有访问用户（含 root 用户）都会被映射为匿名用户或用户组。<br>no_all_squash：所有访问用户（含 root 用户）均保持原有的 UID/GID 信息。<br>root_squash：将来访的 root 用户映射为匿名用户或用户组，非 root 用户保持原有的 UID/GID 信息。<br>no_root_squash：与 no_all_squash 效果一致，所有访问用户（含 root 用户）均保持原有的 UID/GID 信息</p>
    */
    @SerializedName("UserPermission")
    @Expose
    private String UserPermission;

    /**
    * <p>规则优先级，参数范围1-100。 其中 1 为最高，100为最低，默认值为100</p>
    */
    @SerializedName("Priority")
    @Expose
    private Long Priority;

    /**
    * <p>权限组规则备注说明</p><p>入参限制：1-255个字符</p>
    */
    @SerializedName("RuleDescription")
    @Expose
    private String RuleDescription;

    /**
     * Get <p>权限组 ID，可通过<a href="https://cloud.tencent.com/document/api/582/38157">DescribeCfsPGroups接口</a>获取</p> 
     * @return PGroupId <p>权限组 ID，可通过<a href="https://cloud.tencent.com/document/api/582/38157">DescribeCfsPGroups接口</a>获取</p>
     */
    public String getPGroupId() {
        return this.PGroupId;
    }

    /**
     * Set <p>权限组 ID，可通过<a href="https://cloud.tencent.com/document/api/582/38157">DescribeCfsPGroups接口</a>获取</p>
     * @param PGroupId <p>权限组 ID，可通过<a href="https://cloud.tencent.com/document/api/582/38157">DescribeCfsPGroups接口</a>获取</p>
     */
    public void setPGroupId(String PGroupId) {
        this.PGroupId = PGroupId;
    }

    /**
     * Get <p>规则 ID，可通过<a href="https://cloud.tencent.com/document/api/582/38156">DescribeCfsRules</a>接口获取</p> 
     * @return RuleId <p>规则 ID，可通过<a href="https://cloud.tencent.com/document/api/582/38156">DescribeCfsRules</a>接口获取</p>
     */
    public String getRuleId() {
        return this.RuleId;
    }

    /**
     * Set <p>规则 ID，可通过<a href="https://cloud.tencent.com/document/api/582/38156">DescribeCfsRules</a>接口获取</p>
     * @param RuleId <p>规则 ID，可通过<a href="https://cloud.tencent.com/document/api/582/38156">DescribeCfsRules</a>接口获取</p>
     */
    public void setRuleId(String RuleId) {
        this.RuleId = RuleId;
    }

    /**
     * Get <p>可以填写单个 IP 或者单个网段，例如 10.1.10.11 或者 10.10.1.0/24。默认来访地址为*表示允许所有。同时需要注意，此处需填写 CVM 的内网 IP。</p> 
     * @return AuthClientIp <p>可以填写单个 IP 或者单个网段，例如 10.1.10.11 或者 10.10.1.0/24。默认来访地址为*表示允许所有。同时需要注意，此处需填写 CVM 的内网 IP。</p>
     */
    public String getAuthClientIp() {
        return this.AuthClientIp;
    }

    /**
     * Set <p>可以填写单个 IP 或者单个网段，例如 10.1.10.11 或者 10.10.1.0/24。默认来访地址为*表示允许所有。同时需要注意，此处需填写 CVM 的内网 IP。</p>
     * @param AuthClientIp <p>可以填写单个 IP 或者单个网段，例如 10.1.10.11 或者 10.10.1.0/24。默认来访地址为*表示允许所有。同时需要注意，此处需填写 CVM 的内网 IP。</p>
     */
    public void setAuthClientIp(String AuthClientIp) {
        this.AuthClientIp = AuthClientIp;
    }

    /**
     * Get <p>读写权限, 值为RO、RW；其中 RO 为只读，RW 为读写，不填默认为只读</p> 
     * @return RWPermission <p>读写权限, 值为RO、RW；其中 RO 为只读，RW 为读写，不填默认为只读</p>
     */
    public String getRWPermission() {
        return this.RWPermission;
    }

    /**
     * Set <p>读写权限, 值为RO、RW；其中 RO 为只读，RW 为读写，不填默认为只读</p>
     * @param RWPermission <p>读写权限, 值为RO、RW；其中 RO 为只读，RW 为读写，不填默认为只读</p>
     */
    public void setRWPermission(String RWPermission) {
        this.RWPermission = RWPermission;
    }

    /**
     * Get <p>用户权限，值为all_squash、no_all_squash、root_squash、no_root_squash，默认值为root_squash<br>all_squash：所有访问用户（含 root 用户）都会被映射为匿名用户或用户组。<br>no_all_squash：所有访问用户（含 root 用户）均保持原有的 UID/GID 信息。<br>root_squash：将来访的 root 用户映射为匿名用户或用户组，非 root 用户保持原有的 UID/GID 信息。<br>no_root_squash：与 no_all_squash 效果一致，所有访问用户（含 root 用户）均保持原有的 UID/GID 信息</p> 
     * @return UserPermission <p>用户权限，值为all_squash、no_all_squash、root_squash、no_root_squash，默认值为root_squash<br>all_squash：所有访问用户（含 root 用户）都会被映射为匿名用户或用户组。<br>no_all_squash：所有访问用户（含 root 用户）均保持原有的 UID/GID 信息。<br>root_squash：将来访的 root 用户映射为匿名用户或用户组，非 root 用户保持原有的 UID/GID 信息。<br>no_root_squash：与 no_all_squash 效果一致，所有访问用户（含 root 用户）均保持原有的 UID/GID 信息</p>
     */
    public String getUserPermission() {
        return this.UserPermission;
    }

    /**
     * Set <p>用户权限，值为all_squash、no_all_squash、root_squash、no_root_squash，默认值为root_squash<br>all_squash：所有访问用户（含 root 用户）都会被映射为匿名用户或用户组。<br>no_all_squash：所有访问用户（含 root 用户）均保持原有的 UID/GID 信息。<br>root_squash：将来访的 root 用户映射为匿名用户或用户组，非 root 用户保持原有的 UID/GID 信息。<br>no_root_squash：与 no_all_squash 效果一致，所有访问用户（含 root 用户）均保持原有的 UID/GID 信息</p>
     * @param UserPermission <p>用户权限，值为all_squash、no_all_squash、root_squash、no_root_squash，默认值为root_squash<br>all_squash：所有访问用户（含 root 用户）都会被映射为匿名用户或用户组。<br>no_all_squash：所有访问用户（含 root 用户）均保持原有的 UID/GID 信息。<br>root_squash：将来访的 root 用户映射为匿名用户或用户组，非 root 用户保持原有的 UID/GID 信息。<br>no_root_squash：与 no_all_squash 效果一致，所有访问用户（含 root 用户）均保持原有的 UID/GID 信息</p>
     */
    public void setUserPermission(String UserPermission) {
        this.UserPermission = UserPermission;
    }

    /**
     * Get <p>规则优先级，参数范围1-100。 其中 1 为最高，100为最低，默认值为100</p> 
     * @return Priority <p>规则优先级，参数范围1-100。 其中 1 为最高，100为最低，默认值为100</p>
     */
    public Long getPriority() {
        return this.Priority;
    }

    /**
     * Set <p>规则优先级，参数范围1-100。 其中 1 为最高，100为最低，默认值为100</p>
     * @param Priority <p>规则优先级，参数范围1-100。 其中 1 为最高，100为最低，默认值为100</p>
     */
    public void setPriority(Long Priority) {
        this.Priority = Priority;
    }

    /**
     * Get <p>权限组规则备注说明</p><p>入参限制：1-255个字符</p> 
     * @return RuleDescription <p>权限组规则备注说明</p><p>入参限制：1-255个字符</p>
     */
    public String getRuleDescription() {
        return this.RuleDescription;
    }

    /**
     * Set <p>权限组规则备注说明</p><p>入参限制：1-255个字符</p>
     * @param RuleDescription <p>权限组规则备注说明</p><p>入参限制：1-255个字符</p>
     */
    public void setRuleDescription(String RuleDescription) {
        this.RuleDescription = RuleDescription;
    }

    public UpdateCfsRuleRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateCfsRuleRequest(UpdateCfsRuleRequest source) {
        if (source.PGroupId != null) {
            this.PGroupId = new String(source.PGroupId);
        }
        if (source.RuleId != null) {
            this.RuleId = new String(source.RuleId);
        }
        if (source.AuthClientIp != null) {
            this.AuthClientIp = new String(source.AuthClientIp);
        }
        if (source.RWPermission != null) {
            this.RWPermission = new String(source.RWPermission);
        }
        if (source.UserPermission != null) {
            this.UserPermission = new String(source.UserPermission);
        }
        if (source.Priority != null) {
            this.Priority = new Long(source.Priority);
        }
        if (source.RuleDescription != null) {
            this.RuleDescription = new String(source.RuleDescription);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PGroupId", this.PGroupId);
        this.setParamSimple(map, prefix + "RuleId", this.RuleId);
        this.setParamSimple(map, prefix + "AuthClientIp", this.AuthClientIp);
        this.setParamSimple(map, prefix + "RWPermission", this.RWPermission);
        this.setParamSimple(map, prefix + "UserPermission", this.UserPermission);
        this.setParamSimple(map, prefix + "Priority", this.Priority);
        this.setParamSimple(map, prefix + "RuleDescription", this.RuleDescription);

    }
}

