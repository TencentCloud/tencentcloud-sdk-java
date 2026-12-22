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

public class KafkaConfigDetailV2 extends AbstractModel {

    /**
    * <p>实例名称 如 云镜测试环境</p>
    */
    @SerializedName("KafkaName")
    @Expose
    private String KafkaName;

    /**
    * <p>实例ID 如 ckafka-ce80kte5</p>
    */
    @SerializedName("KafkaId")
    @Expose
    private String KafkaId;

    /**
    * <p>接入方式，1公网域名接入，2支撑环境接入，3其他接入, 4 vpc接入</p>
    */
    @SerializedName("AccessMethod")
    @Expose
    private Long AccessMethod;

    /**
    * <p>接入地址</p>
    */
    @SerializedName("KafkaAddr")
    @Expose
    private String KafkaAddr;

    /**
    * <p>用户名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UserName")
    @Expose
    private String UserName;

    /**
    * <p>0不用密码，1有密码</p>
    */
    @SerializedName("HasPwd")
    @Expose
    private Long HasPwd;

    /**
    * <p>密码</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Password")
    @Expose
    private String Password;

    /**
    * <p>是否启用SSL</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EnableSSL")
    @Expose
    private Long EnableSSL;

    /**
    * <p>kafka uin</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CkafkaUin")
    @Expose
    private String CkafkaUin;

    /**
    * <p>地域</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>峰值带宽</p>
    */
    @SerializedName("BandWidth")
    @Expose
    private Long BandWidth;

    /**
    * <p>磁盘容量</p>
    */
    @SerializedName("DiskSize")
    @Expose
    private Long DiskSize;

    /**
    * <p>kafka版本</p>
    */
    @SerializedName("KafkaVersion")
    @Expose
    private String KafkaVersion;

    /**
    * <p>vpcid</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>子网id</p>
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>投递状态，1：健康，2：告警，3：异常</p>
    */
    @SerializedName("InstanceStatus")
    @Expose
    private Long InstanceStatus;

    /**
    * <p>密码格式类型：0-密文，1-明文</p><p>枚举值：</p><ul><li>0： 密文</li><li>1： 明文</li></ul>
    */
    @SerializedName("PasswordType")
    @Expose
    private Long PasswordType;

    /**
     * Get <p>实例名称 如 云镜测试环境</p> 
     * @return KafkaName <p>实例名称 如 云镜测试环境</p>
     */
    public String getKafkaName() {
        return this.KafkaName;
    }

    /**
     * Set <p>实例名称 如 云镜测试环境</p>
     * @param KafkaName <p>实例名称 如 云镜测试环境</p>
     */
    public void setKafkaName(String KafkaName) {
        this.KafkaName = KafkaName;
    }

    /**
     * Get <p>实例ID 如 ckafka-ce80kte5</p> 
     * @return KafkaId <p>实例ID 如 ckafka-ce80kte5</p>
     */
    public String getKafkaId() {
        return this.KafkaId;
    }

    /**
     * Set <p>实例ID 如 ckafka-ce80kte5</p>
     * @param KafkaId <p>实例ID 如 ckafka-ce80kte5</p>
     */
    public void setKafkaId(String KafkaId) {
        this.KafkaId = KafkaId;
    }

    /**
     * Get <p>接入方式，1公网域名接入，2支撑环境接入，3其他接入, 4 vpc接入</p> 
     * @return AccessMethod <p>接入方式，1公网域名接入，2支撑环境接入，3其他接入, 4 vpc接入</p>
     */
    public Long getAccessMethod() {
        return this.AccessMethod;
    }

    /**
     * Set <p>接入方式，1公网域名接入，2支撑环境接入，3其他接入, 4 vpc接入</p>
     * @param AccessMethod <p>接入方式，1公网域名接入，2支撑环境接入，3其他接入, 4 vpc接入</p>
     */
    public void setAccessMethod(Long AccessMethod) {
        this.AccessMethod = AccessMethod;
    }

    /**
     * Get <p>接入地址</p> 
     * @return KafkaAddr <p>接入地址</p>
     */
    public String getKafkaAddr() {
        return this.KafkaAddr;
    }

    /**
     * Set <p>接入地址</p>
     * @param KafkaAddr <p>接入地址</p>
     */
    public void setKafkaAddr(String KafkaAddr) {
        this.KafkaAddr = KafkaAddr;
    }

    /**
     * Get <p>用户名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UserName <p>用户名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUserName() {
        return this.UserName;
    }

    /**
     * Set <p>用户名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UserName <p>用户名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUserName(String UserName) {
        this.UserName = UserName;
    }

    /**
     * Get <p>0不用密码，1有密码</p> 
     * @return HasPwd <p>0不用密码，1有密码</p>
     */
    public Long getHasPwd() {
        return this.HasPwd;
    }

    /**
     * Set <p>0不用密码，1有密码</p>
     * @param HasPwd <p>0不用密码，1有密码</p>
     */
    public void setHasPwd(Long HasPwd) {
        this.HasPwd = HasPwd;
    }

    /**
     * Get <p>密码</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Password <p>密码</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPassword() {
        return this.Password;
    }

    /**
     * Set <p>密码</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Password <p>密码</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPassword(String Password) {
        this.Password = Password;
    }

    /**
     * Get <p>是否启用SSL</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EnableSSL <p>是否启用SSL</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getEnableSSL() {
        return this.EnableSSL;
    }

    /**
     * Set <p>是否启用SSL</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EnableSSL <p>是否启用SSL</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEnableSSL(Long EnableSSL) {
        this.EnableSSL = EnableSSL;
    }

    /**
     * Get <p>kafka uin</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CkafkaUin <p>kafka uin</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCkafkaUin() {
        return this.CkafkaUin;
    }

    /**
     * Set <p>kafka uin</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CkafkaUin <p>kafka uin</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCkafkaUin(String CkafkaUin) {
        this.CkafkaUin = CkafkaUin;
    }

    /**
     * Get <p>地域</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Region <p>地域</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>地域</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Region <p>地域</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>峰值带宽</p> 
     * @return BandWidth <p>峰值带宽</p>
     */
    public Long getBandWidth() {
        return this.BandWidth;
    }

    /**
     * Set <p>峰值带宽</p>
     * @param BandWidth <p>峰值带宽</p>
     */
    public void setBandWidth(Long BandWidth) {
        this.BandWidth = BandWidth;
    }

    /**
     * Get <p>磁盘容量</p> 
     * @return DiskSize <p>磁盘容量</p>
     */
    public Long getDiskSize() {
        return this.DiskSize;
    }

    /**
     * Set <p>磁盘容量</p>
     * @param DiskSize <p>磁盘容量</p>
     */
    public void setDiskSize(Long DiskSize) {
        this.DiskSize = DiskSize;
    }

    /**
     * Get <p>kafka版本</p> 
     * @return KafkaVersion <p>kafka版本</p>
     */
    public String getKafkaVersion() {
        return this.KafkaVersion;
    }

    /**
     * Set <p>kafka版本</p>
     * @param KafkaVersion <p>kafka版本</p>
     */
    public void setKafkaVersion(String KafkaVersion) {
        this.KafkaVersion = KafkaVersion;
    }

    /**
     * Get <p>vpcid</p> 
     * @return VpcId <p>vpcid</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>vpcid</p>
     * @param VpcId <p>vpcid</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>子网id</p> 
     * @return SubnetId <p>子网id</p>
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>子网id</p>
     * @param SubnetId <p>子网id</p>
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>投递状态，1：健康，2：告警，3：异常</p> 
     * @return InstanceStatus <p>投递状态，1：健康，2：告警，3：异常</p>
     */
    public Long getInstanceStatus() {
        return this.InstanceStatus;
    }

    /**
     * Set <p>投递状态，1：健康，2：告警，3：异常</p>
     * @param InstanceStatus <p>投递状态，1：健康，2：告警，3：异常</p>
     */
    public void setInstanceStatus(Long InstanceStatus) {
        this.InstanceStatus = InstanceStatus;
    }

    /**
     * Get <p>密码格式类型：0-密文，1-明文</p><p>枚举值：</p><ul><li>0： 密文</li><li>1： 明文</li></ul> 
     * @return PasswordType <p>密码格式类型：0-密文，1-明文</p><p>枚举值：</p><ul><li>0： 密文</li><li>1： 明文</li></ul>
     */
    public Long getPasswordType() {
        return this.PasswordType;
    }

    /**
     * Set <p>密码格式类型：0-密文，1-明文</p><p>枚举值：</p><ul><li>0： 密文</li><li>1： 明文</li></ul>
     * @param PasswordType <p>密码格式类型：0-密文，1-明文</p><p>枚举值：</p><ul><li>0： 密文</li><li>1： 明文</li></ul>
     */
    public void setPasswordType(Long PasswordType) {
        this.PasswordType = PasswordType;
    }

    public KafkaConfigDetailV2() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public KafkaConfigDetailV2(KafkaConfigDetailV2 source) {
        if (source.KafkaName != null) {
            this.KafkaName = new String(source.KafkaName);
        }
        if (source.KafkaId != null) {
            this.KafkaId = new String(source.KafkaId);
        }
        if (source.AccessMethod != null) {
            this.AccessMethod = new Long(source.AccessMethod);
        }
        if (source.KafkaAddr != null) {
            this.KafkaAddr = new String(source.KafkaAddr);
        }
        if (source.UserName != null) {
            this.UserName = new String(source.UserName);
        }
        if (source.HasPwd != null) {
            this.HasPwd = new Long(source.HasPwd);
        }
        if (source.Password != null) {
            this.Password = new String(source.Password);
        }
        if (source.EnableSSL != null) {
            this.EnableSSL = new Long(source.EnableSSL);
        }
        if (source.CkafkaUin != null) {
            this.CkafkaUin = new String(source.CkafkaUin);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.BandWidth != null) {
            this.BandWidth = new Long(source.BandWidth);
        }
        if (source.DiskSize != null) {
            this.DiskSize = new Long(source.DiskSize);
        }
        if (source.KafkaVersion != null) {
            this.KafkaVersion = new String(source.KafkaVersion);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.InstanceStatus != null) {
            this.InstanceStatus = new Long(source.InstanceStatus);
        }
        if (source.PasswordType != null) {
            this.PasswordType = new Long(source.PasswordType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "KafkaName", this.KafkaName);
        this.setParamSimple(map, prefix + "KafkaId", this.KafkaId);
        this.setParamSimple(map, prefix + "AccessMethod", this.AccessMethod);
        this.setParamSimple(map, prefix + "KafkaAddr", this.KafkaAddr);
        this.setParamSimple(map, prefix + "UserName", this.UserName);
        this.setParamSimple(map, prefix + "HasPwd", this.HasPwd);
        this.setParamSimple(map, prefix + "Password", this.Password);
        this.setParamSimple(map, prefix + "EnableSSL", this.EnableSSL);
        this.setParamSimple(map, prefix + "CkafkaUin", this.CkafkaUin);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "BandWidth", this.BandWidth);
        this.setParamSimple(map, prefix + "DiskSize", this.DiskSize);
        this.setParamSimple(map, prefix + "KafkaVersion", this.KafkaVersion);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "InstanceStatus", this.InstanceStatus);
        this.setParamSimple(map, prefix + "PasswordType", this.PasswordType);

    }
}

