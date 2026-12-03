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
package com.tencentcloudapi.emr.v20190103.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class TerminateClusterNodesRequest extends AbstractModel {

    /**
    * <p>实例ID</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>销毁资源列表</p>
    */
    @SerializedName("CvmInstanceIds")
    @Expose
    private String [] CvmInstanceIds;

    /**
    * <p>销毁节点类型取值范围：<br>  <li>MASTER</li><br>  <li>TASK</li><br>  <li>CORE</li><br>  <li>ROUTER</li></p>
    */
    @SerializedName("NodeFlag")
    @Expose
    private String NodeFlag;

    /**
    * <p>优雅缩容开关<br>  <li>true:开启</li><br>  <li>false:不开启</li></p>
    */
    @SerializedName("GraceDownFlag")
    @Expose
    private Boolean GraceDownFlag;

    /**
    * <p>优雅缩容等待时间,时间范围60到1800  单位秒</p>
    */
    @SerializedName("GraceDownTime")
    @Expose
    private Long GraceDownTime;

    /**
    * <p>节点缩容前脚本</p>
    */
    @SerializedName("PreScaleInScriptConfig")
    @Expose
    private PreScaleInScriptConfig PreScaleInScriptConfig;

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
     * Get <p>销毁资源列表</p> 
     * @return CvmInstanceIds <p>销毁资源列表</p>
     */
    public String [] getCvmInstanceIds() {
        return this.CvmInstanceIds;
    }

    /**
     * Set <p>销毁资源列表</p>
     * @param CvmInstanceIds <p>销毁资源列表</p>
     */
    public void setCvmInstanceIds(String [] CvmInstanceIds) {
        this.CvmInstanceIds = CvmInstanceIds;
    }

    /**
     * Get <p>销毁节点类型取值范围：<br>  <li>MASTER</li><br>  <li>TASK</li><br>  <li>CORE</li><br>  <li>ROUTER</li></p> 
     * @return NodeFlag <p>销毁节点类型取值范围：<br>  <li>MASTER</li><br>  <li>TASK</li><br>  <li>CORE</li><br>  <li>ROUTER</li></p>
     */
    public String getNodeFlag() {
        return this.NodeFlag;
    }

    /**
     * Set <p>销毁节点类型取值范围：<br>  <li>MASTER</li><br>  <li>TASK</li><br>  <li>CORE</li><br>  <li>ROUTER</li></p>
     * @param NodeFlag <p>销毁节点类型取值范围：<br>  <li>MASTER</li><br>  <li>TASK</li><br>  <li>CORE</li><br>  <li>ROUTER</li></p>
     */
    public void setNodeFlag(String NodeFlag) {
        this.NodeFlag = NodeFlag;
    }

    /**
     * Get <p>优雅缩容开关<br>  <li>true:开启</li><br>  <li>false:不开启</li></p> 
     * @return GraceDownFlag <p>优雅缩容开关<br>  <li>true:开启</li><br>  <li>false:不开启</li></p>
     */
    public Boolean getGraceDownFlag() {
        return this.GraceDownFlag;
    }

    /**
     * Set <p>优雅缩容开关<br>  <li>true:开启</li><br>  <li>false:不开启</li></p>
     * @param GraceDownFlag <p>优雅缩容开关<br>  <li>true:开启</li><br>  <li>false:不开启</li></p>
     */
    public void setGraceDownFlag(Boolean GraceDownFlag) {
        this.GraceDownFlag = GraceDownFlag;
    }

    /**
     * Get <p>优雅缩容等待时间,时间范围60到1800  单位秒</p> 
     * @return GraceDownTime <p>优雅缩容等待时间,时间范围60到1800  单位秒</p>
     */
    public Long getGraceDownTime() {
        return this.GraceDownTime;
    }

    /**
     * Set <p>优雅缩容等待时间,时间范围60到1800  单位秒</p>
     * @param GraceDownTime <p>优雅缩容等待时间,时间范围60到1800  单位秒</p>
     */
    public void setGraceDownTime(Long GraceDownTime) {
        this.GraceDownTime = GraceDownTime;
    }

    /**
     * Get <p>节点缩容前脚本</p> 
     * @return PreScaleInScriptConfig <p>节点缩容前脚本</p>
     */
    public PreScaleInScriptConfig getPreScaleInScriptConfig() {
        return this.PreScaleInScriptConfig;
    }

    /**
     * Set <p>节点缩容前脚本</p>
     * @param PreScaleInScriptConfig <p>节点缩容前脚本</p>
     */
    public void setPreScaleInScriptConfig(PreScaleInScriptConfig PreScaleInScriptConfig) {
        this.PreScaleInScriptConfig = PreScaleInScriptConfig;
    }

    public TerminateClusterNodesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TerminateClusterNodesRequest(TerminateClusterNodesRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.CvmInstanceIds != null) {
            this.CvmInstanceIds = new String[source.CvmInstanceIds.length];
            for (int i = 0; i < source.CvmInstanceIds.length; i++) {
                this.CvmInstanceIds[i] = new String(source.CvmInstanceIds[i]);
            }
        }
        if (source.NodeFlag != null) {
            this.NodeFlag = new String(source.NodeFlag);
        }
        if (source.GraceDownFlag != null) {
            this.GraceDownFlag = new Boolean(source.GraceDownFlag);
        }
        if (source.GraceDownTime != null) {
            this.GraceDownTime = new Long(source.GraceDownTime);
        }
        if (source.PreScaleInScriptConfig != null) {
            this.PreScaleInScriptConfig = new PreScaleInScriptConfig(source.PreScaleInScriptConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamArraySimple(map, prefix + "CvmInstanceIds.", this.CvmInstanceIds);
        this.setParamSimple(map, prefix + "NodeFlag", this.NodeFlag);
        this.setParamSimple(map, prefix + "GraceDownFlag", this.GraceDownFlag);
        this.setParamSimple(map, prefix + "GraceDownTime", this.GraceDownTime);
        this.setParamObj(map, prefix + "PreScaleInScriptConfig.", this.PreScaleInScriptConfig);

    }
}

