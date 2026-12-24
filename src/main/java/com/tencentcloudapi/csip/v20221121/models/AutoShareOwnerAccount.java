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

public class AutoShareOwnerAccount extends AbstractModel {

    /**
    * 账号 AppID。
    */
    @SerializedName("AppID")
    @Expose
    private Long AppID;

    /**
    * 账号 UIN。
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * 账号昵称。多云账号优先返回账号自填的标识名。
    */
    @SerializedName("NickName")
    @Expose
    private String NickName;

    /**
    * 账号所属云类型
枚举值：
0：腾讯云
1：亚马逊云
2：微软云
3：谷歌云
4：阿里云
5：华为云
    */
    @SerializedName("CloudType")
    @Expose
    private Long CloudType;

    /**
    * 该账号是否可管理全部集团成员。true 表示可管理全部成员；false 表示仅管理部分成员的委派管理员，不能作为订单账号保存。
    */
    @SerializedName("ManageAllMembers")
    @Expose
    private Boolean ManageAllMembers;

    /**
     * Get 账号 AppID。 
     * @return AppID 账号 AppID。
     */
    public Long getAppID() {
        return this.AppID;
    }

    /**
     * Set 账号 AppID。
     * @param AppID 账号 AppID。
     */
    public void setAppID(Long AppID) {
        this.AppID = AppID;
    }

    /**
     * Get 账号 UIN。 
     * @return Uin 账号 UIN。
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set 账号 UIN。
     * @param Uin 账号 UIN。
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get 账号昵称。多云账号优先返回账号自填的标识名。 
     * @return NickName 账号昵称。多云账号优先返回账号自填的标识名。
     */
    public String getNickName() {
        return this.NickName;
    }

    /**
     * Set 账号昵称。多云账号优先返回账号自填的标识名。
     * @param NickName 账号昵称。多云账号优先返回账号自填的标识名。
     */
    public void setNickName(String NickName) {
        this.NickName = NickName;
    }

    /**
     * Get 账号所属云类型
枚举值：
0：腾讯云
1：亚马逊云
2：微软云
3：谷歌云
4：阿里云
5：华为云 
     * @return CloudType 账号所属云类型
枚举值：
0：腾讯云
1：亚马逊云
2：微软云
3：谷歌云
4：阿里云
5：华为云
     */
    public Long getCloudType() {
        return this.CloudType;
    }

    /**
     * Set 账号所属云类型
枚举值：
0：腾讯云
1：亚马逊云
2：微软云
3：谷歌云
4：阿里云
5：华为云
     * @param CloudType 账号所属云类型
枚举值：
0：腾讯云
1：亚马逊云
2：微软云
3：谷歌云
4：阿里云
5：华为云
     */
    public void setCloudType(Long CloudType) {
        this.CloudType = CloudType;
    }

    /**
     * Get 该账号是否可管理全部集团成员。true 表示可管理全部成员；false 表示仅管理部分成员的委派管理员，不能作为订单账号保存。 
     * @return ManageAllMembers 该账号是否可管理全部集团成员。true 表示可管理全部成员；false 表示仅管理部分成员的委派管理员，不能作为订单账号保存。
     */
    public Boolean getManageAllMembers() {
        return this.ManageAllMembers;
    }

    /**
     * Set 该账号是否可管理全部集团成员。true 表示可管理全部成员；false 表示仅管理部分成员的委派管理员，不能作为订单账号保存。
     * @param ManageAllMembers 该账号是否可管理全部集团成员。true 表示可管理全部成员；false 表示仅管理部分成员的委派管理员，不能作为订单账号保存。
     */
    public void setManageAllMembers(Boolean ManageAllMembers) {
        this.ManageAllMembers = ManageAllMembers;
    }

    public AutoShareOwnerAccount() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AutoShareOwnerAccount(AutoShareOwnerAccount source) {
        if (source.AppID != null) {
            this.AppID = new Long(source.AppID);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.NickName != null) {
            this.NickName = new String(source.NickName);
        }
        if (source.CloudType != null) {
            this.CloudType = new Long(source.CloudType);
        }
        if (source.ManageAllMembers != null) {
            this.ManageAllMembers = new Boolean(source.ManageAllMembers);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AppID", this.AppID);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "NickName", this.NickName);
        this.setParamSimple(map, prefix + "CloudType", this.CloudType);
        this.setParamSimple(map, prefix + "ManageAllMembers", this.ManageAllMembers);

    }
}

