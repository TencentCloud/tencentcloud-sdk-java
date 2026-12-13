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
package com.tencentcloudapi.ssm.v20190923.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateRotationStatusRequest extends AbstractModel {

    /**
    * <p>云产品凭据名称。</p>
    */
    @SerializedName("SecretName")
    @Expose
    private String SecretName;

    /**
    * <p>是否开启轮转。</p><p>枚举值：</p><ul><li>true： 开启轮转</li><li>false： 禁止轮转</li></ul>
    */
    @SerializedName("EnableRotation")
    @Expose
    private Boolean EnableRotation;

    /**
    * <p>轮转周期，以天为单位。开启轮转时需传入符合该凭据类型要求的周期。</p>
    */
    @SerializedName("Frequency")
    @Expose
    private Long Frequency;

    /**
    * <p>用户设置的期望开始轮转时间。开启轮转时，不填则使用当前时间。</p><p>参数格式：YYYY-MM-DD hh:mm:ss</p><p>入参限制：传入时须晚于当前时间。</p>
    */
    @SerializedName("RotationBeginTime")
    @Expose
    private String RotationBeginTime;

    /**
    * <p>凭据所属腾讯云主账号 UIN。</p><p>参数格式：十进制主账号 UIN 字符串。</p><p>不传或传入当前账号 UIN 时，操作当前账号的凭据；操作其他账号的凭据时，需满足相应的账号关系、角色和权限要求。</p>
    */
    @SerializedName("OwnerUin")
    @Expose
    private String OwnerUin;

    /**
     * Get <p>云产品凭据名称。</p> 
     * @return SecretName <p>云产品凭据名称。</p>
     */
    public String getSecretName() {
        return this.SecretName;
    }

    /**
     * Set <p>云产品凭据名称。</p>
     * @param SecretName <p>云产品凭据名称。</p>
     */
    public void setSecretName(String SecretName) {
        this.SecretName = SecretName;
    }

    /**
     * Get <p>是否开启轮转。</p><p>枚举值：</p><ul><li>true： 开启轮转</li><li>false： 禁止轮转</li></ul> 
     * @return EnableRotation <p>是否开启轮转。</p><p>枚举值：</p><ul><li>true： 开启轮转</li><li>false： 禁止轮转</li></ul>
     */
    public Boolean getEnableRotation() {
        return this.EnableRotation;
    }

    /**
     * Set <p>是否开启轮转。</p><p>枚举值：</p><ul><li>true： 开启轮转</li><li>false： 禁止轮转</li></ul>
     * @param EnableRotation <p>是否开启轮转。</p><p>枚举值：</p><ul><li>true： 开启轮转</li><li>false： 禁止轮转</li></ul>
     */
    public void setEnableRotation(Boolean EnableRotation) {
        this.EnableRotation = EnableRotation;
    }

    /**
     * Get <p>轮转周期，以天为单位。开启轮转时需传入符合该凭据类型要求的周期。</p> 
     * @return Frequency <p>轮转周期，以天为单位。开启轮转时需传入符合该凭据类型要求的周期。</p>
     */
    public Long getFrequency() {
        return this.Frequency;
    }

    /**
     * Set <p>轮转周期，以天为单位。开启轮转时需传入符合该凭据类型要求的周期。</p>
     * @param Frequency <p>轮转周期，以天为单位。开启轮转时需传入符合该凭据类型要求的周期。</p>
     */
    public void setFrequency(Long Frequency) {
        this.Frequency = Frequency;
    }

    /**
     * Get <p>用户设置的期望开始轮转时间。开启轮转时，不填则使用当前时间。</p><p>参数格式：YYYY-MM-DD hh:mm:ss</p><p>入参限制：传入时须晚于当前时间。</p> 
     * @return RotationBeginTime <p>用户设置的期望开始轮转时间。开启轮转时，不填则使用当前时间。</p><p>参数格式：YYYY-MM-DD hh:mm:ss</p><p>入参限制：传入时须晚于当前时间。</p>
     */
    public String getRotationBeginTime() {
        return this.RotationBeginTime;
    }

    /**
     * Set <p>用户设置的期望开始轮转时间。开启轮转时，不填则使用当前时间。</p><p>参数格式：YYYY-MM-DD hh:mm:ss</p><p>入参限制：传入时须晚于当前时间。</p>
     * @param RotationBeginTime <p>用户设置的期望开始轮转时间。开启轮转时，不填则使用当前时间。</p><p>参数格式：YYYY-MM-DD hh:mm:ss</p><p>入参限制：传入时须晚于当前时间。</p>
     */
    public void setRotationBeginTime(String RotationBeginTime) {
        this.RotationBeginTime = RotationBeginTime;
    }

    /**
     * Get <p>凭据所属腾讯云主账号 UIN。</p><p>参数格式：十进制主账号 UIN 字符串。</p><p>不传或传入当前账号 UIN 时，操作当前账号的凭据；操作其他账号的凭据时，需满足相应的账号关系、角色和权限要求。</p> 
     * @return OwnerUin <p>凭据所属腾讯云主账号 UIN。</p><p>参数格式：十进制主账号 UIN 字符串。</p><p>不传或传入当前账号 UIN 时，操作当前账号的凭据；操作其他账号的凭据时，需满足相应的账号关系、角色和权限要求。</p>
     */
    public String getOwnerUin() {
        return this.OwnerUin;
    }

    /**
     * Set <p>凭据所属腾讯云主账号 UIN。</p><p>参数格式：十进制主账号 UIN 字符串。</p><p>不传或传入当前账号 UIN 时，操作当前账号的凭据；操作其他账号的凭据时，需满足相应的账号关系、角色和权限要求。</p>
     * @param OwnerUin <p>凭据所属腾讯云主账号 UIN。</p><p>参数格式：十进制主账号 UIN 字符串。</p><p>不传或传入当前账号 UIN 时，操作当前账号的凭据；操作其他账号的凭据时，需满足相应的账号关系、角色和权限要求。</p>
     */
    public void setOwnerUin(String OwnerUin) {
        this.OwnerUin = OwnerUin;
    }

    public UpdateRotationStatusRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateRotationStatusRequest(UpdateRotationStatusRequest source) {
        if (source.SecretName != null) {
            this.SecretName = new String(source.SecretName);
        }
        if (source.EnableRotation != null) {
            this.EnableRotation = new Boolean(source.EnableRotation);
        }
        if (source.Frequency != null) {
            this.Frequency = new Long(source.Frequency);
        }
        if (source.RotationBeginTime != null) {
            this.RotationBeginTime = new String(source.RotationBeginTime);
        }
        if (source.OwnerUin != null) {
            this.OwnerUin = new String(source.OwnerUin);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SecretName", this.SecretName);
        this.setParamSimple(map, prefix + "EnableRotation", this.EnableRotation);
        this.setParamSimple(map, prefix + "Frequency", this.Frequency);
        this.setParamSimple(map, prefix + "RotationBeginTime", this.RotationBeginTime);
        this.setParamSimple(map, prefix + "OwnerUin", this.OwnerUin);

    }
}

