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

public class DeviceActiveResult extends AbstractModel {

    /**
    * <p>模板ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ModelId")
    @Expose
    private String ModelId;

    /**
    * <p>SN信息</p>
    */
    @SerializedName("Sn")
    @Expose
    private String Sn;

    /**
    * <p>设备激活结果（错误码）</p><p>枚举值：</p><ul><li>0： 激活成功</li><li>50011： 系统错误</li><li>50012： 产品不存在</li><li>50013： 设备不存在</li><li>50014： 产品无权限</li><li>50015： 不是音视频产品</li><li>50016： SN格式错误</li><li>50017： 激活码类型错误</li><li>50018： 激活次数限频</li><li>50019： 激活码不足</li><li>50020： SN已暂停</li></ul>
    */
    @SerializedName("ErrCode")
    @Expose
    private Long ErrCode;

    /**
    * <p>错误信息</p>
    */
    @SerializedName("ErrMessage")
    @Expose
    private String ErrMessage;

    /**
    * <p>过期时间</p>
    */
    @SerializedName("ExpireTime")
    @Expose
    private Long ExpireTime;

    /**
     * Get <p>模板ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ModelId <p>模板ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @deprecated
     */
    @Deprecated
    public String getModelId() {
        return this.ModelId;
    }

    /**
     * Set <p>模板ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ModelId <p>模板ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @deprecated
     */
    @Deprecated
    public void setModelId(String ModelId) {
        this.ModelId = ModelId;
    }

    /**
     * Get <p>SN信息</p> 
     * @return Sn <p>SN信息</p>
     */
    public String getSn() {
        return this.Sn;
    }

    /**
     * Set <p>SN信息</p>
     * @param Sn <p>SN信息</p>
     */
    public void setSn(String Sn) {
        this.Sn = Sn;
    }

    /**
     * Get <p>设备激活结果（错误码）</p><p>枚举值：</p><ul><li>0： 激活成功</li><li>50011： 系统错误</li><li>50012： 产品不存在</li><li>50013： 设备不存在</li><li>50014： 产品无权限</li><li>50015： 不是音视频产品</li><li>50016： SN格式错误</li><li>50017： 激活码类型错误</li><li>50018： 激活次数限频</li><li>50019： 激活码不足</li><li>50020： SN已暂停</li></ul> 
     * @return ErrCode <p>设备激活结果（错误码）</p><p>枚举值：</p><ul><li>0： 激活成功</li><li>50011： 系统错误</li><li>50012： 产品不存在</li><li>50013： 设备不存在</li><li>50014： 产品无权限</li><li>50015： 不是音视频产品</li><li>50016： SN格式错误</li><li>50017： 激活码类型错误</li><li>50018： 激活次数限频</li><li>50019： 激活码不足</li><li>50020： SN已暂停</li></ul>
     */
    public Long getErrCode() {
        return this.ErrCode;
    }

    /**
     * Set <p>设备激活结果（错误码）</p><p>枚举值：</p><ul><li>0： 激活成功</li><li>50011： 系统错误</li><li>50012： 产品不存在</li><li>50013： 设备不存在</li><li>50014： 产品无权限</li><li>50015： 不是音视频产品</li><li>50016： SN格式错误</li><li>50017： 激活码类型错误</li><li>50018： 激活次数限频</li><li>50019： 激活码不足</li><li>50020： SN已暂停</li></ul>
     * @param ErrCode <p>设备激活结果（错误码）</p><p>枚举值：</p><ul><li>0： 激活成功</li><li>50011： 系统错误</li><li>50012： 产品不存在</li><li>50013： 设备不存在</li><li>50014： 产品无权限</li><li>50015： 不是音视频产品</li><li>50016： SN格式错误</li><li>50017： 激活码类型错误</li><li>50018： 激活次数限频</li><li>50019： 激活码不足</li><li>50020： SN已暂停</li></ul>
     */
    public void setErrCode(Long ErrCode) {
        this.ErrCode = ErrCode;
    }

    /**
     * Get <p>错误信息</p> 
     * @return ErrMessage <p>错误信息</p>
     */
    public String getErrMessage() {
        return this.ErrMessage;
    }

    /**
     * Set <p>错误信息</p>
     * @param ErrMessage <p>错误信息</p>
     */
    public void setErrMessage(String ErrMessage) {
        this.ErrMessage = ErrMessage;
    }

    /**
     * Get <p>过期时间</p> 
     * @return ExpireTime <p>过期时间</p>
     */
    public Long getExpireTime() {
        return this.ExpireTime;
    }

    /**
     * Set <p>过期时间</p>
     * @param ExpireTime <p>过期时间</p>
     */
    public void setExpireTime(Long ExpireTime) {
        this.ExpireTime = ExpireTime;
    }

    public DeviceActiveResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeviceActiveResult(DeviceActiveResult source) {
        if (source.ModelId != null) {
            this.ModelId = new String(source.ModelId);
        }
        if (source.Sn != null) {
            this.Sn = new String(source.Sn);
        }
        if (source.ErrCode != null) {
            this.ErrCode = new Long(source.ErrCode);
        }
        if (source.ErrMessage != null) {
            this.ErrMessage = new String(source.ErrMessage);
        }
        if (source.ExpireTime != null) {
            this.ExpireTime = new Long(source.ExpireTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ModelId", this.ModelId);
        this.setParamSimple(map, prefix + "Sn", this.Sn);
        this.setParamSimple(map, prefix + "ErrCode", this.ErrCode);
        this.setParamSimple(map, prefix + "ErrMessage", this.ErrMessage);
        this.setParamSimple(map, prefix + "ExpireTime", this.ExpireTime);

    }
}

