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
package com.tencentcloudapi.bh.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class OperationTask extends AbstractModel {

    /**
    * <p>运维任务主键ID</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>运维任务ID</p>
    */
    @SerializedName("OperationId")
    @Expose
    private String OperationId;

    /**
    * <p>运维任务名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>创建用户</p>
    */
    @SerializedName("UserName")
    @Expose
    private String UserName;

    /**
    * <p>运维人员姓名</p>
    */
    @SerializedName("RealName")
    @Expose
    private String RealName;

    /**
    * <p>任务类型，1 - 手工执行任务， 2 - 周期性任务</p>
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * <p>周期性任务执行间隔时间</p><p>单位：天</p>
    */
    @SerializedName("Period")
    @Expose
    private Long Period;

    /**
    * <p>下次执行时间</p>
    */
    @SerializedName("NextTime")
    @Expose
    private String NextTime;

    /**
    * <p>首次执行时间</p>
    */
    @SerializedName("FirstTime")
    @Expose
    private String FirstTime;

    /**
     * Get <p>运维任务主键ID</p> 
     * @return Id <p>运维任务主键ID</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>运维任务主键ID</p>
     * @param Id <p>运维任务主键ID</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>运维任务ID</p> 
     * @return OperationId <p>运维任务ID</p>
     */
    public String getOperationId() {
        return this.OperationId;
    }

    /**
     * Set <p>运维任务ID</p>
     * @param OperationId <p>运维任务ID</p>
     */
    public void setOperationId(String OperationId) {
        this.OperationId = OperationId;
    }

    /**
     * Get <p>运维任务名称</p> 
     * @return Name <p>运维任务名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>运维任务名称</p>
     * @param Name <p>运维任务名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>创建用户</p> 
     * @return UserName <p>创建用户</p>
     */
    public String getUserName() {
        return this.UserName;
    }

    /**
     * Set <p>创建用户</p>
     * @param UserName <p>创建用户</p>
     */
    public void setUserName(String UserName) {
        this.UserName = UserName;
    }

    /**
     * Get <p>运维人员姓名</p> 
     * @return RealName <p>运维人员姓名</p>
     */
    public String getRealName() {
        return this.RealName;
    }

    /**
     * Set <p>运维人员姓名</p>
     * @param RealName <p>运维人员姓名</p>
     */
    public void setRealName(String RealName) {
        this.RealName = RealName;
    }

    /**
     * Get <p>任务类型，1 - 手工执行任务， 2 - 周期性任务</p> 
     * @return Type <p>任务类型，1 - 手工执行任务， 2 - 周期性任务</p>
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set <p>任务类型，1 - 手工执行任务， 2 - 周期性任务</p>
     * @param Type <p>任务类型，1 - 手工执行任务， 2 - 周期性任务</p>
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get <p>周期性任务执行间隔时间</p><p>单位：天</p> 
     * @return Period <p>周期性任务执行间隔时间</p><p>单位：天</p>
     */
    public Long getPeriod() {
        return this.Period;
    }

    /**
     * Set <p>周期性任务执行间隔时间</p><p>单位：天</p>
     * @param Period <p>周期性任务执行间隔时间</p><p>单位：天</p>
     */
    public void setPeriod(Long Period) {
        this.Period = Period;
    }

    /**
     * Get <p>下次执行时间</p> 
     * @return NextTime <p>下次执行时间</p>
     */
    public String getNextTime() {
        return this.NextTime;
    }

    /**
     * Set <p>下次执行时间</p>
     * @param NextTime <p>下次执行时间</p>
     */
    public void setNextTime(String NextTime) {
        this.NextTime = NextTime;
    }

    /**
     * Get <p>首次执行时间</p> 
     * @return FirstTime <p>首次执行时间</p>
     */
    public String getFirstTime() {
        return this.FirstTime;
    }

    /**
     * Set <p>首次执行时间</p>
     * @param FirstTime <p>首次执行时间</p>
     */
    public void setFirstTime(String FirstTime) {
        this.FirstTime = FirstTime;
    }

    public OperationTask() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public OperationTask(OperationTask source) {
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.OperationId != null) {
            this.OperationId = new String(source.OperationId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.UserName != null) {
            this.UserName = new String(source.UserName);
        }
        if (source.RealName != null) {
            this.RealName = new String(source.RealName);
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.Period != null) {
            this.Period = new Long(source.Period);
        }
        if (source.NextTime != null) {
            this.NextTime = new String(source.NextTime);
        }
        if (source.FirstTime != null) {
            this.FirstTime = new String(source.FirstTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "OperationId", this.OperationId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "UserName", this.UserName);
        this.setParamSimple(map, prefix + "RealName", this.RealName);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Period", this.Period);
        this.setParamSimple(map, prefix + "NextTime", this.NextTime);
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);

    }
}

