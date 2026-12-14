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

public class PreExecuteFileSetting extends AbstractModel {

    /**
    * <p>脚本在COS上路径</p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>执行脚本参数</p>
    */
    @SerializedName("Args")
    @Expose
    private String Args;

    /**
    * <p>COS的Bucket名称</p>
    */
    @SerializedName("Bucket")
    @Expose
    private String Bucket;

    /**
    * <p>COS的Region名称</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>COS的Domain数据</p>
    */
    @SerializedName("Domain")
    @Expose
    private String Domain;

    /**
    * <p>执行顺序</p>
    */
    @SerializedName("RunOrder")
    @Expose
    private Long RunOrder;

    /**
    * <p>resourceAfter（资源申请完成、主机初始化完成后）、clusterBefore（软件安装完成后、集群启动前）、clusterAfter（集群启动完成后）、serviceBefore（节点销毁（缩容）流程中）</p>
    */
    @SerializedName("WhenRun")
    @Expose
    private String WhenRun;

    /**
    * <p>脚本文件名</p>
    */
    @SerializedName("CosFileName")
    @Expose
    private String CosFileName;

    /**
    * <p>脚本的cos地址</p>
    */
    @SerializedName("CosFileURI")
    @Expose
    private String CosFileURI;

    /**
    * <p>cos的SecretId</p>
    */
    @SerializedName("CosSecretId")
    @Expose
    private String CosSecretId;

    /**
    * <p>Cos的SecretKey</p>
    */
    @SerializedName("CosSecretKey")
    @Expose
    private String CosSecretKey;

    /**
    * <p>cos的appid</p>
    */
    @SerializedName("AppId")
    @Expose
    private String AppId;

    /**
    * <p>备注</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * <p>节点类型</p>
    */
    @SerializedName("NodeTypes")
    @Expose
    private String [] NodeTypes;

    /**
    * <p>脚本执行规则</p>
    */
    @SerializedName("FailurePolicy")
    @Expose
    private String FailurePolicy;

    /**
     * Get <p>脚本在COS上路径</p> 
     * @return Path <p>脚本在COS上路径</p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>脚本在COS上路径</p>
     * @param Path <p>脚本在COS上路径</p>
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>执行脚本参数</p> 
     * @return Args <p>执行脚本参数</p>
     */
    public String getArgs() {
        return this.Args;
    }

    /**
     * Set <p>执行脚本参数</p>
     * @param Args <p>执行脚本参数</p>
     */
    public void setArgs(String Args) {
        this.Args = Args;
    }

    /**
     * Get <p>COS的Bucket名称</p> 
     * @return Bucket <p>COS的Bucket名称</p>
     */
    public String getBucket() {
        return this.Bucket;
    }

    /**
     * Set <p>COS的Bucket名称</p>
     * @param Bucket <p>COS的Bucket名称</p>
     */
    public void setBucket(String Bucket) {
        this.Bucket = Bucket;
    }

    /**
     * Get <p>COS的Region名称</p> 
     * @return Region <p>COS的Region名称</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>COS的Region名称</p>
     * @param Region <p>COS的Region名称</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>COS的Domain数据</p> 
     * @return Domain <p>COS的Domain数据</p>
     */
    public String getDomain() {
        return this.Domain;
    }

    /**
     * Set <p>COS的Domain数据</p>
     * @param Domain <p>COS的Domain数据</p>
     */
    public void setDomain(String Domain) {
        this.Domain = Domain;
    }

    /**
     * Get <p>执行顺序</p> 
     * @return RunOrder <p>执行顺序</p>
     */
    public Long getRunOrder() {
        return this.RunOrder;
    }

    /**
     * Set <p>执行顺序</p>
     * @param RunOrder <p>执行顺序</p>
     */
    public void setRunOrder(Long RunOrder) {
        this.RunOrder = RunOrder;
    }

    /**
     * Get <p>resourceAfter（资源申请完成、主机初始化完成后）、clusterBefore（软件安装完成后、集群启动前）、clusterAfter（集群启动完成后）、serviceBefore（节点销毁（缩容）流程中）</p> 
     * @return WhenRun <p>resourceAfter（资源申请完成、主机初始化完成后）、clusterBefore（软件安装完成后、集群启动前）、clusterAfter（集群启动完成后）、serviceBefore（节点销毁（缩容）流程中）</p>
     */
    public String getWhenRun() {
        return this.WhenRun;
    }

    /**
     * Set <p>resourceAfter（资源申请完成、主机初始化完成后）、clusterBefore（软件安装完成后、集群启动前）、clusterAfter（集群启动完成后）、serviceBefore（节点销毁（缩容）流程中）</p>
     * @param WhenRun <p>resourceAfter（资源申请完成、主机初始化完成后）、clusterBefore（软件安装完成后、集群启动前）、clusterAfter（集群启动完成后）、serviceBefore（节点销毁（缩容）流程中）</p>
     */
    public void setWhenRun(String WhenRun) {
        this.WhenRun = WhenRun;
    }

    /**
     * Get <p>脚本文件名</p> 
     * @return CosFileName <p>脚本文件名</p>
     */
    public String getCosFileName() {
        return this.CosFileName;
    }

    /**
     * Set <p>脚本文件名</p>
     * @param CosFileName <p>脚本文件名</p>
     */
    public void setCosFileName(String CosFileName) {
        this.CosFileName = CosFileName;
    }

    /**
     * Get <p>脚本的cos地址</p> 
     * @return CosFileURI <p>脚本的cos地址</p>
     */
    public String getCosFileURI() {
        return this.CosFileURI;
    }

    /**
     * Set <p>脚本的cos地址</p>
     * @param CosFileURI <p>脚本的cos地址</p>
     */
    public void setCosFileURI(String CosFileURI) {
        this.CosFileURI = CosFileURI;
    }

    /**
     * Get <p>cos的SecretId</p> 
     * @return CosSecretId <p>cos的SecretId</p>
     */
    public String getCosSecretId() {
        return this.CosSecretId;
    }

    /**
     * Set <p>cos的SecretId</p>
     * @param CosSecretId <p>cos的SecretId</p>
     */
    public void setCosSecretId(String CosSecretId) {
        this.CosSecretId = CosSecretId;
    }

    /**
     * Get <p>Cos的SecretKey</p> 
     * @return CosSecretKey <p>Cos的SecretKey</p>
     */
    public String getCosSecretKey() {
        return this.CosSecretKey;
    }

    /**
     * Set <p>Cos的SecretKey</p>
     * @param CosSecretKey <p>Cos的SecretKey</p>
     */
    public void setCosSecretKey(String CosSecretKey) {
        this.CosSecretKey = CosSecretKey;
    }

    /**
     * Get <p>cos的appid</p> 
     * @return AppId <p>cos的appid</p>
     */
    public String getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>cos的appid</p>
     * @param AppId <p>cos的appid</p>
     */
    public void setAppId(String AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>备注</p> 
     * @return Remark <p>备注</p>
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set <p>备注</p>
     * @param Remark <p>备注</p>
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    /**
     * Get <p>节点类型</p> 
     * @return NodeTypes <p>节点类型</p>
     */
    public String [] getNodeTypes() {
        return this.NodeTypes;
    }

    /**
     * Set <p>节点类型</p>
     * @param NodeTypes <p>节点类型</p>
     */
    public void setNodeTypes(String [] NodeTypes) {
        this.NodeTypes = NodeTypes;
    }

    /**
     * Get <p>脚本执行规则</p> 
     * @return FailurePolicy <p>脚本执行规则</p>
     */
    public String getFailurePolicy() {
        return this.FailurePolicy;
    }

    /**
     * Set <p>脚本执行规则</p>
     * @param FailurePolicy <p>脚本执行规则</p>
     */
    public void setFailurePolicy(String FailurePolicy) {
        this.FailurePolicy = FailurePolicy;
    }

    public PreExecuteFileSetting() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PreExecuteFileSetting(PreExecuteFileSetting source) {
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.Args != null) {
            this.Args = new String(source.Args);
        }
        if (source.Bucket != null) {
            this.Bucket = new String(source.Bucket);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.Domain != null) {
            this.Domain = new String(source.Domain);
        }
        if (source.RunOrder != null) {
            this.RunOrder = new Long(source.RunOrder);
        }
        if (source.WhenRun != null) {
            this.WhenRun = new String(source.WhenRun);
        }
        if (source.CosFileName != null) {
            this.CosFileName = new String(source.CosFileName);
        }
        if (source.CosFileURI != null) {
            this.CosFileURI = new String(source.CosFileURI);
        }
        if (source.CosSecretId != null) {
            this.CosSecretId = new String(source.CosSecretId);
        }
        if (source.CosSecretKey != null) {
            this.CosSecretKey = new String(source.CosSecretKey);
        }
        if (source.AppId != null) {
            this.AppId = new String(source.AppId);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.NodeTypes != null) {
            this.NodeTypes = new String[source.NodeTypes.length];
            for (int i = 0; i < source.NodeTypes.length; i++) {
                this.NodeTypes[i] = new String(source.NodeTypes[i]);
            }
        }
        if (source.FailurePolicy != null) {
            this.FailurePolicy = new String(source.FailurePolicy);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "Args", this.Args);
        this.setParamSimple(map, prefix + "Bucket", this.Bucket);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "Domain", this.Domain);
        this.setParamSimple(map, prefix + "RunOrder", this.RunOrder);
        this.setParamSimple(map, prefix + "WhenRun", this.WhenRun);
        this.setParamSimple(map, prefix + "CosFileName", this.CosFileName);
        this.setParamSimple(map, prefix + "CosFileURI", this.CosFileURI);
        this.setParamSimple(map, prefix + "CosSecretId", this.CosSecretId);
        this.setParamSimple(map, prefix + "CosSecretKey", this.CosSecretKey);
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamArraySimple(map, prefix + "NodeTypes.", this.NodeTypes);
        this.setParamSimple(map, prefix + "FailurePolicy", this.FailurePolicy);

    }
}

