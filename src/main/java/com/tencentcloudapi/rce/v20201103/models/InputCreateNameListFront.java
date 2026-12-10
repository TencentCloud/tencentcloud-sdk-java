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
package com.tencentcloudapi.rce.v20201103.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class InputCreateNameListFront extends AbstractModel {

    /**
    * <p>名单名称</p>
    */
    @SerializedName("ListName")
    @Expose
    private String ListName;

    /**
    * <p>名单类型 [1 黑名单 2白名单]</p>
    */
    @SerializedName("ListType")
    @Expose
    private Long ListType;

    /**
    * <p>数据类型</p><p>枚举值：</p><ul><li>1： 手机号</li><li>2： qqOpenId</li><li>3： wechatOpenId</li><li>4： ip</li><li>6： idfa</li><li>7： imei</li></ul>
    */
    @SerializedName("DataType")
    @Expose
    private Long DataType;

    /**
    * <p>描述</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * <p>加密类型[0 无需加密 1 MD5加密 2 SHA256加密]</p>
    */
    @SerializedName("EncryptionType")
    @Expose
    private Long EncryptionType;

    /**
    * <p>场景Code，all_scene代表全部场景</p>
    */
    @SerializedName("SceneCode")
    @Expose
    private String SceneCode;

    /**
     * Get <p>名单名称</p> 
     * @return ListName <p>名单名称</p>
     */
    public String getListName() {
        return this.ListName;
    }

    /**
     * Set <p>名单名称</p>
     * @param ListName <p>名单名称</p>
     */
    public void setListName(String ListName) {
        this.ListName = ListName;
    }

    /**
     * Get <p>名单类型 [1 黑名单 2白名单]</p> 
     * @return ListType <p>名单类型 [1 黑名单 2白名单]</p>
     */
    public Long getListType() {
        return this.ListType;
    }

    /**
     * Set <p>名单类型 [1 黑名单 2白名单]</p>
     * @param ListType <p>名单类型 [1 黑名单 2白名单]</p>
     */
    public void setListType(Long ListType) {
        this.ListType = ListType;
    }

    /**
     * Get <p>数据类型</p><p>枚举值：</p><ul><li>1： 手机号</li><li>2： qqOpenId</li><li>3： wechatOpenId</li><li>4： ip</li><li>6： idfa</li><li>7： imei</li></ul> 
     * @return DataType <p>数据类型</p><p>枚举值：</p><ul><li>1： 手机号</li><li>2： qqOpenId</li><li>3： wechatOpenId</li><li>4： ip</li><li>6： idfa</li><li>7： imei</li></ul>
     */
    public Long getDataType() {
        return this.DataType;
    }

    /**
     * Set <p>数据类型</p><p>枚举值：</p><ul><li>1： 手机号</li><li>2： qqOpenId</li><li>3： wechatOpenId</li><li>4： ip</li><li>6： idfa</li><li>7： imei</li></ul>
     * @param DataType <p>数据类型</p><p>枚举值：</p><ul><li>1： 手机号</li><li>2： qqOpenId</li><li>3： wechatOpenId</li><li>4： ip</li><li>6： idfa</li><li>7： imei</li></ul>
     */
    public void setDataType(Long DataType) {
        this.DataType = DataType;
    }

    /**
     * Get <p>描述</p> 
     * @return Remark <p>描述</p>
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set <p>描述</p>
     * @param Remark <p>描述</p>
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    /**
     * Get <p>加密类型[0 无需加密 1 MD5加密 2 SHA256加密]</p> 
     * @return EncryptionType <p>加密类型[0 无需加密 1 MD5加密 2 SHA256加密]</p>
     */
    public Long getEncryptionType() {
        return this.EncryptionType;
    }

    /**
     * Set <p>加密类型[0 无需加密 1 MD5加密 2 SHA256加密]</p>
     * @param EncryptionType <p>加密类型[0 无需加密 1 MD5加密 2 SHA256加密]</p>
     */
    public void setEncryptionType(Long EncryptionType) {
        this.EncryptionType = EncryptionType;
    }

    /**
     * Get <p>场景Code，all_scene代表全部场景</p> 
     * @return SceneCode <p>场景Code，all_scene代表全部场景</p>
     */
    public String getSceneCode() {
        return this.SceneCode;
    }

    /**
     * Set <p>场景Code，all_scene代表全部场景</p>
     * @param SceneCode <p>场景Code，all_scene代表全部场景</p>
     */
    public void setSceneCode(String SceneCode) {
        this.SceneCode = SceneCode;
    }

    public InputCreateNameListFront() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InputCreateNameListFront(InputCreateNameListFront source) {
        if (source.ListName != null) {
            this.ListName = new String(source.ListName);
        }
        if (source.ListType != null) {
            this.ListType = new Long(source.ListType);
        }
        if (source.DataType != null) {
            this.DataType = new Long(source.DataType);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.EncryptionType != null) {
            this.EncryptionType = new Long(source.EncryptionType);
        }
        if (source.SceneCode != null) {
            this.SceneCode = new String(source.SceneCode);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ListName", this.ListName);
        this.setParamSimple(map, prefix + "ListType", this.ListType);
        this.setParamSimple(map, prefix + "DataType", this.DataType);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamSimple(map, prefix + "EncryptionType", this.EncryptionType);
        this.setParamSimple(map, prefix + "SceneCode", this.SceneCode);

    }
}

