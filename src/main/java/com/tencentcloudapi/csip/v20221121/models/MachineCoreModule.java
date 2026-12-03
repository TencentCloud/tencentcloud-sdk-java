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

public class MachineCoreModule extends AbstractModel {

    /**
    * <p>描述</p>
    */
    @SerializedName("Desc")
    @Expose
    private String Desc;

    /**
    * <p>首次采集时间（Unix时间戳）</p>
    */
    @SerializedName("FirstTime")
    @Expose
    private Long FirstTime;

    /**
    * <p>内核模块ID</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>是否新增</p>
    */
    @SerializedName("IsNew")
    @Expose
    private Long IsNew;

    /**
    * <p>主机基本信息</p>
    */
    @SerializedName("MachineInfo")
    @Expose
    private MachineBaseInfo MachineInfo;

    /**
    * <p>依赖模块数</p>
    */
    @SerializedName("ModuleCount")
    @Expose
    private Long ModuleCount;

    /**
    * <p>名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>路径</p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>被依赖进程数</p>
    */
    @SerializedName("ProcessCount")
    @Expose
    private Long ProcessCount;

    /**
    * <p>大小</p>
    */
    @SerializedName("Size")
    @Expose
    private Long Size;

    /**
    * <p>数据更新时间（Unix时间戳）</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private Long UpdateTime;

    /**
    * <p>版本</p>
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
     * Get <p>描述</p> 
     * @return Desc <p>描述</p>
     */
    public String getDesc() {
        return this.Desc;
    }

    /**
     * Set <p>描述</p>
     * @param Desc <p>描述</p>
     */
    public void setDesc(String Desc) {
        this.Desc = Desc;
    }

    /**
     * Get <p>首次采集时间（Unix时间戳）</p> 
     * @return FirstTime <p>首次采集时间（Unix时间戳）</p>
     */
    public Long getFirstTime() {
        return this.FirstTime;
    }

    /**
     * Set <p>首次采集时间（Unix时间戳）</p>
     * @param FirstTime <p>首次采集时间（Unix时间戳）</p>
     */
    public void setFirstTime(Long FirstTime) {
        this.FirstTime = FirstTime;
    }

    /**
     * Get <p>内核模块ID</p> 
     * @return Id <p>内核模块ID</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>内核模块ID</p>
     * @param Id <p>内核模块ID</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>是否新增</p> 
     * @return IsNew <p>是否新增</p>
     */
    public Long getIsNew() {
        return this.IsNew;
    }

    /**
     * Set <p>是否新增</p>
     * @param IsNew <p>是否新增</p>
     */
    public void setIsNew(Long IsNew) {
        this.IsNew = IsNew;
    }

    /**
     * Get <p>主机基本信息</p> 
     * @return MachineInfo <p>主机基本信息</p>
     */
    public MachineBaseInfo getMachineInfo() {
        return this.MachineInfo;
    }

    /**
     * Set <p>主机基本信息</p>
     * @param MachineInfo <p>主机基本信息</p>
     */
    public void setMachineInfo(MachineBaseInfo MachineInfo) {
        this.MachineInfo = MachineInfo;
    }

    /**
     * Get <p>依赖模块数</p> 
     * @return ModuleCount <p>依赖模块数</p>
     */
    public Long getModuleCount() {
        return this.ModuleCount;
    }

    /**
     * Set <p>依赖模块数</p>
     * @param ModuleCount <p>依赖模块数</p>
     */
    public void setModuleCount(Long ModuleCount) {
        this.ModuleCount = ModuleCount;
    }

    /**
     * Get <p>名称</p> 
     * @return Name <p>名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>名称</p>
     * @param Name <p>名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>路径</p> 
     * @return Path <p>路径</p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>路径</p>
     * @param Path <p>路径</p>
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>被依赖进程数</p> 
     * @return ProcessCount <p>被依赖进程数</p>
     */
    public Long getProcessCount() {
        return this.ProcessCount;
    }

    /**
     * Set <p>被依赖进程数</p>
     * @param ProcessCount <p>被依赖进程数</p>
     */
    public void setProcessCount(Long ProcessCount) {
        this.ProcessCount = ProcessCount;
    }

    /**
     * Get <p>大小</p> 
     * @return Size <p>大小</p>
     */
    public Long getSize() {
        return this.Size;
    }

    /**
     * Set <p>大小</p>
     * @param Size <p>大小</p>
     */
    public void setSize(Long Size) {
        this.Size = Size;
    }

    /**
     * Get <p>数据更新时间（Unix时间戳）</p> 
     * @return UpdateTime <p>数据更新时间（Unix时间戳）</p>
     */
    public Long getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>数据更新时间（Unix时间戳）</p>
     * @param UpdateTime <p>数据更新时间（Unix时间戳）</p>
     */
    public void setUpdateTime(Long UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>版本</p> 
     * @return Version <p>版本</p>
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set <p>版本</p>
     * @param Version <p>版本</p>
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    public MachineCoreModule() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MachineCoreModule(MachineCoreModule source) {
        if (source.Desc != null) {
            this.Desc = new String(source.Desc);
        }
        if (source.FirstTime != null) {
            this.FirstTime = new Long(source.FirstTime);
        }
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.IsNew != null) {
            this.IsNew = new Long(source.IsNew);
        }
        if (source.MachineInfo != null) {
            this.MachineInfo = new MachineBaseInfo(source.MachineInfo);
        }
        if (source.ModuleCount != null) {
            this.ModuleCount = new Long(source.ModuleCount);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.ProcessCount != null) {
            this.ProcessCount = new Long(source.ProcessCount);
        }
        if (source.Size != null) {
            this.Size = new Long(source.Size);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new Long(source.UpdateTime);
        }
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Desc", this.Desc);
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "IsNew", this.IsNew);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);
        this.setParamSimple(map, prefix + "ModuleCount", this.ModuleCount);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "ProcessCount", this.ProcessCount);
        this.setParamSimple(map, prefix + "Size", this.Size);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "Version", this.Version);

    }
}

