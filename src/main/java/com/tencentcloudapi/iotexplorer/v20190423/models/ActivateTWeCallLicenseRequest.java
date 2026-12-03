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
package com.tencentcloudapi.iotexplorer.v20190423.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ActivateTWeCallLicenseRequest extends AbstractModel {

    /**
    * <p>微信通话(TWeCall)激活码规格：0-体验套餐；1-基础版；3-高级版；5-纯音频</p><p>枚举值：</p><ul><li>0： 体验套餐</li><li>1： 基础版</li><li>2： 高级版</li><li>5： 纯音频</li></ul>
    */
    @SerializedName("PkgType")
    @Expose
    private Long PkgType;

    /**
    * <p>参数已弃用，不用传参</p>
    */
    @SerializedName("MiniProgramAppId")
    @Expose
    private String MiniProgramAppId;

    /**
    * <p>待激活的微信通话服务设备列表。每一个Sn必须是在平台创建的产品ID_设备名称的组合</p>
    */
    @SerializedName("DeviceList")
    @Expose
    private TWeCallInfo [] DeviceList;

    /**
     * Get <p>微信通话(TWeCall)激活码规格：0-体验套餐；1-基础版；3-高级版；5-纯音频</p><p>枚举值：</p><ul><li>0： 体验套餐</li><li>1： 基础版</li><li>2： 高级版</li><li>5： 纯音频</li></ul> 
     * @return PkgType <p>微信通话(TWeCall)激活码规格：0-体验套餐；1-基础版；3-高级版；5-纯音频</p><p>枚举值：</p><ul><li>0： 体验套餐</li><li>1： 基础版</li><li>2： 高级版</li><li>5： 纯音频</li></ul>
     */
    public Long getPkgType() {
        return this.PkgType;
    }

    /**
     * Set <p>微信通话(TWeCall)激活码规格：0-体验套餐；1-基础版；3-高级版；5-纯音频</p><p>枚举值：</p><ul><li>0： 体验套餐</li><li>1： 基础版</li><li>2： 高级版</li><li>5： 纯音频</li></ul>
     * @param PkgType <p>微信通话(TWeCall)激活码规格：0-体验套餐；1-基础版；3-高级版；5-纯音频</p><p>枚举值：</p><ul><li>0： 体验套餐</li><li>1： 基础版</li><li>2： 高级版</li><li>5： 纯音频</li></ul>
     */
    public void setPkgType(Long PkgType) {
        this.PkgType = PkgType;
    }

    /**
     * Get <p>参数已弃用，不用传参</p> 
     * @return MiniProgramAppId <p>参数已弃用，不用传参</p>
     * @deprecated
     */
    @Deprecated
    public String getMiniProgramAppId() {
        return this.MiniProgramAppId;
    }

    /**
     * Set <p>参数已弃用，不用传参</p>
     * @param MiniProgramAppId <p>参数已弃用，不用传参</p>
     * @deprecated
     */
    @Deprecated
    public void setMiniProgramAppId(String MiniProgramAppId) {
        this.MiniProgramAppId = MiniProgramAppId;
    }

    /**
     * Get <p>待激活的微信通话服务设备列表。每一个Sn必须是在平台创建的产品ID_设备名称的组合</p> 
     * @return DeviceList <p>待激活的微信通话服务设备列表。每一个Sn必须是在平台创建的产品ID_设备名称的组合</p>
     */
    public TWeCallInfo [] getDeviceList() {
        return this.DeviceList;
    }

    /**
     * Set <p>待激活的微信通话服务设备列表。每一个Sn必须是在平台创建的产品ID_设备名称的组合</p>
     * @param DeviceList <p>待激活的微信通话服务设备列表。每一个Sn必须是在平台创建的产品ID_设备名称的组合</p>
     */
    public void setDeviceList(TWeCallInfo [] DeviceList) {
        this.DeviceList = DeviceList;
    }

    public ActivateTWeCallLicenseRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ActivateTWeCallLicenseRequest(ActivateTWeCallLicenseRequest source) {
        if (source.PkgType != null) {
            this.PkgType = new Long(source.PkgType);
        }
        if (source.MiniProgramAppId != null) {
            this.MiniProgramAppId = new String(source.MiniProgramAppId);
        }
        if (source.DeviceList != null) {
            this.DeviceList = new TWeCallInfo[source.DeviceList.length];
            for (int i = 0; i < source.DeviceList.length; i++) {
                this.DeviceList[i] = new TWeCallInfo(source.DeviceList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PkgType", this.PkgType);
        this.setParamSimple(map, prefix + "MiniProgramAppId", this.MiniProgramAppId);
        this.setParamArrayObj(map, prefix + "DeviceList.", this.DeviceList);

    }
}

