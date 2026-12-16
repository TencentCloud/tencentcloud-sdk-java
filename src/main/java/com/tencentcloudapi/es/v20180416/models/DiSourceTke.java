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
package com.tencentcloudapi.es.v20180416.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DiSourceTke extends AbstractModel {

    /**
    * <p>数据源所属vpc id，创建后不允许修改</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>tke实例id，创建后不允许修改</p>
    */
    @SerializedName("TkeId")
    @Expose
    private String TkeId;

    /**
    * <p>tke包含的命名空间</p>
    */
    @SerializedName("IncludeNamespaces")
    @Expose
    private String [] IncludeNamespaces;

    /**
    * <p>tke不包含的命名空间</p>
    */
    @SerializedName("ExcludeNamespaces")
    @Expose
    private String [] ExcludeNamespaces;

    /**
    * <p>tke容器名称</p>
    */
    @SerializedName("ContainerName")
    @Expose
    private String ContainerName;

    /**
    * <p>tke日志内容过滤</p>
    */
    @SerializedName("LogFilters")
    @Expose
    private String LogFilters;

    /**
    * <p>tke beats配置项</p>
    */
    @SerializedName("ConfigContent")
    @Expose
    private String ConfigContent;

    /**
    * <p>tke pod标签</p>
    */
    @SerializedName("PodLabel")
    @Expose
    private DiSourceTkePodLabel [] PodLabel;

    /**
    * <p>/</p>
    */
    @SerializedName("InputType")
    @Expose
    private String InputType;

    /**
    * <p>tke 日志采集路径</p>
    */
    @SerializedName("InputPath")
    @Expose
    private String InputPath;

    /**
     * Get <p>数据源所属vpc id，创建后不允许修改</p> 
     * @return VpcId <p>数据源所属vpc id，创建后不允许修改</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>数据源所属vpc id，创建后不允许修改</p>
     * @param VpcId <p>数据源所属vpc id，创建后不允许修改</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>tke实例id，创建后不允许修改</p> 
     * @return TkeId <p>tke实例id，创建后不允许修改</p>
     */
    public String getTkeId() {
        return this.TkeId;
    }

    /**
     * Set <p>tke实例id，创建后不允许修改</p>
     * @param TkeId <p>tke实例id，创建后不允许修改</p>
     */
    public void setTkeId(String TkeId) {
        this.TkeId = TkeId;
    }

    /**
     * Get <p>tke包含的命名空间</p> 
     * @return IncludeNamespaces <p>tke包含的命名空间</p>
     */
    public String [] getIncludeNamespaces() {
        return this.IncludeNamespaces;
    }

    /**
     * Set <p>tke包含的命名空间</p>
     * @param IncludeNamespaces <p>tke包含的命名空间</p>
     */
    public void setIncludeNamespaces(String [] IncludeNamespaces) {
        this.IncludeNamespaces = IncludeNamespaces;
    }

    /**
     * Get <p>tke不包含的命名空间</p> 
     * @return ExcludeNamespaces <p>tke不包含的命名空间</p>
     */
    public String [] getExcludeNamespaces() {
        return this.ExcludeNamespaces;
    }

    /**
     * Set <p>tke不包含的命名空间</p>
     * @param ExcludeNamespaces <p>tke不包含的命名空间</p>
     */
    public void setExcludeNamespaces(String [] ExcludeNamespaces) {
        this.ExcludeNamespaces = ExcludeNamespaces;
    }

    /**
     * Get <p>tke容器名称</p> 
     * @return ContainerName <p>tke容器名称</p>
     */
    public String getContainerName() {
        return this.ContainerName;
    }

    /**
     * Set <p>tke容器名称</p>
     * @param ContainerName <p>tke容器名称</p>
     */
    public void setContainerName(String ContainerName) {
        this.ContainerName = ContainerName;
    }

    /**
     * Get <p>tke日志内容过滤</p> 
     * @return LogFilters <p>tke日志内容过滤</p>
     */
    public String getLogFilters() {
        return this.LogFilters;
    }

    /**
     * Set <p>tke日志内容过滤</p>
     * @param LogFilters <p>tke日志内容过滤</p>
     */
    public void setLogFilters(String LogFilters) {
        this.LogFilters = LogFilters;
    }

    /**
     * Get <p>tke beats配置项</p> 
     * @return ConfigContent <p>tke beats配置项</p>
     */
    public String getConfigContent() {
        return this.ConfigContent;
    }

    /**
     * Set <p>tke beats配置项</p>
     * @param ConfigContent <p>tke beats配置项</p>
     */
    public void setConfigContent(String ConfigContent) {
        this.ConfigContent = ConfigContent;
    }

    /**
     * Get <p>tke pod标签</p> 
     * @return PodLabel <p>tke pod标签</p>
     */
    public DiSourceTkePodLabel [] getPodLabel() {
        return this.PodLabel;
    }

    /**
     * Set <p>tke pod标签</p>
     * @param PodLabel <p>tke pod标签</p>
     */
    public void setPodLabel(DiSourceTkePodLabel [] PodLabel) {
        this.PodLabel = PodLabel;
    }

    /**
     * Get <p>/</p> 
     * @return InputType <p>/</p>
     */
    public String getInputType() {
        return this.InputType;
    }

    /**
     * Set <p>/</p>
     * @param InputType <p>/</p>
     */
    public void setInputType(String InputType) {
        this.InputType = InputType;
    }

    /**
     * Get <p>tke 日志采集路径</p> 
     * @return InputPath <p>tke 日志采集路径</p>
     */
    public String getInputPath() {
        return this.InputPath;
    }

    /**
     * Set <p>tke 日志采集路径</p>
     * @param InputPath <p>tke 日志采集路径</p>
     */
    public void setInputPath(String InputPath) {
        this.InputPath = InputPath;
    }

    public DiSourceTke() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DiSourceTke(DiSourceTke source) {
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.TkeId != null) {
            this.TkeId = new String(source.TkeId);
        }
        if (source.IncludeNamespaces != null) {
            this.IncludeNamespaces = new String[source.IncludeNamespaces.length];
            for (int i = 0; i < source.IncludeNamespaces.length; i++) {
                this.IncludeNamespaces[i] = new String(source.IncludeNamespaces[i]);
            }
        }
        if (source.ExcludeNamespaces != null) {
            this.ExcludeNamespaces = new String[source.ExcludeNamespaces.length];
            for (int i = 0; i < source.ExcludeNamespaces.length; i++) {
                this.ExcludeNamespaces[i] = new String(source.ExcludeNamespaces[i]);
            }
        }
        if (source.ContainerName != null) {
            this.ContainerName = new String(source.ContainerName);
        }
        if (source.LogFilters != null) {
            this.LogFilters = new String(source.LogFilters);
        }
        if (source.ConfigContent != null) {
            this.ConfigContent = new String(source.ConfigContent);
        }
        if (source.PodLabel != null) {
            this.PodLabel = new DiSourceTkePodLabel[source.PodLabel.length];
            for (int i = 0; i < source.PodLabel.length; i++) {
                this.PodLabel[i] = new DiSourceTkePodLabel(source.PodLabel[i]);
            }
        }
        if (source.InputType != null) {
            this.InputType = new String(source.InputType);
        }
        if (source.InputPath != null) {
            this.InputPath = new String(source.InputPath);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "TkeId", this.TkeId);
        this.setParamArraySimple(map, prefix + "IncludeNamespaces.", this.IncludeNamespaces);
        this.setParamArraySimple(map, prefix + "ExcludeNamespaces.", this.ExcludeNamespaces);
        this.setParamSimple(map, prefix + "ContainerName", this.ContainerName);
        this.setParamSimple(map, prefix + "LogFilters", this.LogFilters);
        this.setParamSimple(map, prefix + "ConfigContent", this.ConfigContent);
        this.setParamArrayObj(map, prefix + "PodLabel.", this.PodLabel);
        this.setParamSimple(map, prefix + "InputType", this.InputType);
        this.setParamSimple(map, prefix + "InputPath", this.InputPath);

    }
}

