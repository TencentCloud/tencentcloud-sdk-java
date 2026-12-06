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
package com.tencentcloudapi.bdrc.v20260330.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class BackupPlan extends AbstractModel {

    /**
    * <p>实例ID</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>备份策略ID</p>
    */
    @SerializedName("AutoBackupPolicyId")
    @Expose
    private String AutoBackupPolicyId;

    /**
    * <p>修改时间</p>
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * <p>创建时间</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>APP ID。<b>仅运营端查询（AppId=1）时返回</b>；普通租户查询的响应中不包含该字段。</p>
    */
    @SerializedName("AppId")
    @Expose
    private Long AppId;

    /**
    * <p>备份数量</p>
    */
    @SerializedName("BackupCount")
    @Expose
    private Long BackupCount;

    /**
    * <p>上次执行时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LastTriggerTime")
    @Expose
    private String LastTriggerTime;

    /**
    * <p>上次执行错误信息，如果为空表示上次执行成功。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LastTriggerError")
    @Expose
    private String LastTriggerError;

    /**
    * <p>备份计划最近一次备份的执行状态。该字段反映最近一次备份动作的结果，而非当前备份组的状态；备份点被删除不会改变该结果。若该备份计划从未触发过备份，则返回 null。</p><p>枚举值：</p><ul><li>SUCCESS： 最近一次备份成功</li><li>CREATING： 最近一次备份进行中</li><li>FAILED： 最近一次备份失败</li></ul><p>默认值：null</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LatestBackupState")
    @Expose
    private String LatestBackupState;

    /**
     * Get <p>实例ID</p> 
     * @return InstanceId <p>实例ID</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例ID</p>
     * @param InstanceId <p>实例ID</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>备份策略ID</p> 
     * @return AutoBackupPolicyId <p>备份策略ID</p>
     */
    public String getAutoBackupPolicyId() {
        return this.AutoBackupPolicyId;
    }

    /**
     * Set <p>备份策略ID</p>
     * @param AutoBackupPolicyId <p>备份策略ID</p>
     */
    public void setAutoBackupPolicyId(String AutoBackupPolicyId) {
        this.AutoBackupPolicyId = AutoBackupPolicyId;
    }

    /**
     * Get <p>修改时间</p> 
     * @return ModifyTime <p>修改时间</p>
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>修改时间</p>
     * @param ModifyTime <p>修改时间</p>
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get <p>创建时间</p> 
     * @return CreateTime <p>创建时间</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间</p>
     * @param CreateTime <p>创建时间</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>APP ID。<b>仅运营端查询（AppId=1）时返回</b>；普通租户查询的响应中不包含该字段。</p> 
     * @return AppId <p>APP ID。<b>仅运营端查询（AppId=1）时返回</b>；普通租户查询的响应中不包含该字段。</p>
     */
    public Long getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>APP ID。<b>仅运营端查询（AppId=1）时返回</b>；普通租户查询的响应中不包含该字段。</p>
     * @param AppId <p>APP ID。<b>仅运营端查询（AppId=1）时返回</b>；普通租户查询的响应中不包含该字段。</p>
     */
    public void setAppId(Long AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>备份数量</p> 
     * @return BackupCount <p>备份数量</p>
     */
    public Long getBackupCount() {
        return this.BackupCount;
    }

    /**
     * Set <p>备份数量</p>
     * @param BackupCount <p>备份数量</p>
     */
    public void setBackupCount(Long BackupCount) {
        this.BackupCount = BackupCount;
    }

    /**
     * Get <p>上次执行时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LastTriggerTime <p>上次执行时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLastTriggerTime() {
        return this.LastTriggerTime;
    }

    /**
     * Set <p>上次执行时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LastTriggerTime <p>上次执行时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLastTriggerTime(String LastTriggerTime) {
        this.LastTriggerTime = LastTriggerTime;
    }

    /**
     * Get <p>上次执行错误信息，如果为空表示上次执行成功。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LastTriggerError <p>上次执行错误信息，如果为空表示上次执行成功。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLastTriggerError() {
        return this.LastTriggerError;
    }

    /**
     * Set <p>上次执行错误信息，如果为空表示上次执行成功。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LastTriggerError <p>上次执行错误信息，如果为空表示上次执行成功。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLastTriggerError(String LastTriggerError) {
        this.LastTriggerError = LastTriggerError;
    }

    /**
     * Get <p>备份计划最近一次备份的执行状态。该字段反映最近一次备份动作的结果，而非当前备份组的状态；备份点被删除不会改变该结果。若该备份计划从未触发过备份，则返回 null。</p><p>枚举值：</p><ul><li>SUCCESS： 最近一次备份成功</li><li>CREATING： 最近一次备份进行中</li><li>FAILED： 最近一次备份失败</li></ul><p>默认值：null</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LatestBackupState <p>备份计划最近一次备份的执行状态。该字段反映最近一次备份动作的结果，而非当前备份组的状态；备份点被删除不会改变该结果。若该备份计划从未触发过备份，则返回 null。</p><p>枚举值：</p><ul><li>SUCCESS： 最近一次备份成功</li><li>CREATING： 最近一次备份进行中</li><li>FAILED： 最近一次备份失败</li></ul><p>默认值：null</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLatestBackupState() {
        return this.LatestBackupState;
    }

    /**
     * Set <p>备份计划最近一次备份的执行状态。该字段反映最近一次备份动作的结果，而非当前备份组的状态；备份点被删除不会改变该结果。若该备份计划从未触发过备份，则返回 null。</p><p>枚举值：</p><ul><li>SUCCESS： 最近一次备份成功</li><li>CREATING： 最近一次备份进行中</li><li>FAILED： 最近一次备份失败</li></ul><p>默认值：null</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LatestBackupState <p>备份计划最近一次备份的执行状态。该字段反映最近一次备份动作的结果，而非当前备份组的状态；备份点被删除不会改变该结果。若该备份计划从未触发过备份，则返回 null。</p><p>枚举值：</p><ul><li>SUCCESS： 最近一次备份成功</li><li>CREATING： 最近一次备份进行中</li><li>FAILED： 最近一次备份失败</li></ul><p>默认值：null</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLatestBackupState(String LatestBackupState) {
        this.LatestBackupState = LatestBackupState;
    }

    public BackupPlan() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BackupPlan(BackupPlan source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.AutoBackupPolicyId != null) {
            this.AutoBackupPolicyId = new String(source.AutoBackupPolicyId);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.AppId != null) {
            this.AppId = new Long(source.AppId);
        }
        if (source.BackupCount != null) {
            this.BackupCount = new Long(source.BackupCount);
        }
        if (source.LastTriggerTime != null) {
            this.LastTriggerTime = new String(source.LastTriggerTime);
        }
        if (source.LastTriggerError != null) {
            this.LastTriggerError = new String(source.LastTriggerError);
        }
        if (source.LatestBackupState != null) {
            this.LatestBackupState = new String(source.LatestBackupState);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "AutoBackupPolicyId", this.AutoBackupPolicyId);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "BackupCount", this.BackupCount);
        this.setParamSimple(map, prefix + "LastTriggerTime", this.LastTriggerTime);
        this.setParamSimple(map, prefix + "LastTriggerError", this.LastTriggerError);
        this.setParamSimple(map, prefix + "LatestBackupState", this.LatestBackupState);

    }
}

