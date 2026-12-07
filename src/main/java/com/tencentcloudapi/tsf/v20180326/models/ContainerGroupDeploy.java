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
package com.tencentcloudapi.tsf.v20180326.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ContainerGroupDeploy extends AbstractModel {

    /**
    * <p>部署组id</p>
    */
    @SerializedName("GroupId")
    @Expose
    private String GroupId;

    /**
    * <p>分组名称</p>
    */
    @SerializedName("GroupName")
    @Expose
    private String GroupName;

    /**
    * <p>实例总数</p>
    */
    @SerializedName("InstanceNum")
    @Expose
    private Long InstanceNum;

    /**
    * <p>已启动实例总数</p>
    */
    @SerializedName("CurrentNum")
    @Expose
    private Long CurrentNum;

    /**
    * <p>镜像server</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Server")
    @Expose
    private String Server;

    /**
    * <p>无</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Reponame")
    @Expose
    private String Reponame;

    /**
    * <p>镜像版本名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TagName")
    @Expose
    private String TagName;

    /**
    * <p>业务容器初始分配的 CPU 核数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CpuRequest")
    @Expose
    private String CpuRequest;

    /**
    * <p>业务容器最大分配的 CPU 核数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CpuLimit")
    @Expose
    private String CpuLimit;

    /**
    * <p>业务容器初始分配的内存 MiB 数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MemRequest")
    @Expose
    private String MemRequest;

    /**
    * <p>业务容器最大分配的内存 MiB 数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MemLimit")
    @Expose
    private String MemLimit;

    /**
    * <p>0:公网 1:集群内访问 2：NodePort</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AccessType")
    @Expose
    private Long AccessType;

    /**
    * <p>端口映射</p>
    */
    @SerializedName("ProtocolPorts")
    @Expose
    private ProtocolPort [] ProtocolPorts;

    /**
    * <p>更新方式：0:快速更新 1:滚动更新</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UpdateType")
    @Expose
    private Long UpdateType;

    /**
    * <p>更新间隔,单位秒</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UpdateIvl")
    @Expose
    private Long UpdateIvl;

    /**
    * <p>jvm参数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("JvmOpts")
    @Expose
    private String JvmOpts;

    /**
    * <p>子网id</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>agent容器初始分配的 CPU 核数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AgentCpuRequest")
    @Expose
    private String AgentCpuRequest;

    /**
    * <p>agent容器最大分配的 CPU 核数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AgentCpuLimit")
    @Expose
    private String AgentCpuLimit;

    /**
    * <p>agent容器初始分配的内存 MiB 数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AgentMemRequest")
    @Expose
    private String AgentMemRequest;

    /**
    * <p>agent容器最大分配的内存 MiB 数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AgentMemLimit")
    @Expose
    private String AgentMemLimit;

    /**
    * <p>istioproxy容器初始分配的 CPU 核数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IstioCpuRequest")
    @Expose
    private String IstioCpuRequest;

    /**
    * <p>istioproxy容器最大分配的 CPU 核数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IstioCpuLimit")
    @Expose
    private String IstioCpuLimit;

    /**
    * <p>istioproxy容器初始分配的内存 MiB 数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IstioMemRequest")
    @Expose
    private String IstioMemRequest;

    /**
    * <p>istioproxy容器最大分配的内存 MiB 数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IstioMemLimit")
    @Expose
    private String IstioMemLimit;

    /**
    * <p>部署组的环境变量数组，这里没有展示 tsf 使用的环境变量，只展示了用户设置的环境变量。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Envs")
    @Expose
    private Env [] Envs;

    /**
    * <p>健康检查配置信息，若不指定该参数，则默认不设置健康检查。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("HealthCheckSettings")
    @Expose
    private HealthCheckSettings HealthCheckSettings;

    /**
    * <p>是否部署Agent容器</p>
    */
    @SerializedName("DeployAgent")
    @Expose
    private Boolean DeployAgent;

    /**
    * <p>部署组备注</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Alias")
    @Expose
    private String Alias;

    /**
    * <p>是否创建 k8s service</p>
    */
    @SerializedName("DisableService")
    @Expose
    private Boolean DisableService;

    /**
    * <p>service 是否为 headless 类型</p>
    */
    @SerializedName("HeadlessService")
    @Expose
    private Boolean HeadlessService;

    /**
    * <p>TcrRepoInfo值</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TcrRepoInfo")
    @Expose
    private TcrRepoInfo TcrRepoInfo;

    /**
    * <p>数据卷信息，数组结构</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("VolumeInfos")
    @Expose
    private VolumeInfo [] VolumeInfos;

    /**
    * <p>数据卷挂载信息，list</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("VolumeMountInfos")
    @Expose
    private VolumeMountInfo [] VolumeMountInfos;

    /**
    * <p>KubeInjectEnable值</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("KubeInjectEnable")
    @Expose
    private Boolean KubeInjectEnable;

    /**
    * <p>仓库类型 (person, tcr)</p>
    */
    @SerializedName("RepoType")
    @Expose
    private String RepoType;

    /**
    * <p>预热配置设置</p>
    */
    @SerializedName("WarmupSetting")
    @Expose
    private WarmupSetting WarmupSetting;

    /**
    * <p>Envoy网关服务配置</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("GatewayConfig")
    @Expose
    private GatewayConfig GatewayConfig;

    /**
    * <p>容器名称</p>
    */
    @SerializedName("ContainerName")
    @Expose
    private String ContainerName;

    /**
    * <p>附加容器列表</p>
    */
    @SerializedName("AdditionalContainerList")
    @Expose
    private GroupContainerInfo [] AdditionalContainerList;

    /**
    * <p>内部容器列表</p>
    */
    @SerializedName("InternalContainerList")
    @Expose
    private GroupContainerInfo [] InternalContainerList;

    /**
    * <p>service列表</p>
    */
    @SerializedName("ServiceSettingList")
    @Expose
    private ServiceSetting [] ServiceSettingList;

    /**
    * <p>mesh版本选择</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MeshSidecarVersion")
    @Expose
    private String MeshSidecarVersion;

    /**
    * <p>工作负载类型</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ContainerKind")
    @Expose
    private String ContainerKind;

    /**
    * <p>容器平台集群 ID；空则回落为 ClusterId</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CpClusterId")
    @Expose
    private String CpClusterId;

    /**
    * <p>部署描述</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DeployDesc")
    @Expose
    private String DeployDesc;

    /**
    * <p>镜像拉取 Secret 名称列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ImagePullSecretList")
    @Expose
    private String [] ImagePullSecretList;

    /**
    * <p>实际使用的 K8s 命名空间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("K8sNamespaceName")
    @Expose
    private String K8sNamespaceName;

    /**
    * <p>可观测配置（agent 资源、业务日志配置等）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ObservabilityConfig")
    @Expose
    private ObservabilityConfig ObservabilityConfig;

    /**
    * <p>StatefulSet 滚动更新 partition</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Partition")
    @Expose
    private Long Partition;

    /**
    * <p>StatefulSet Pod 管理策略</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PodManagementPolicyType")
    @Expose
    private String PodManagementPolicyType;

    /**
    * <p>DB 中镜像仓库名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RepoNameFromDB")
    @Expose
    private String RepoNameFromDB;

    /**
    * <p>Pod 重启策略</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RestartPolicy")
    @Expose
    private String RestartPolicy;

    /**
    * <p>容器启动参数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RunArg")
    @Expose
    private String RunArg;

    /**
    * <p>容器启动命令</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RunCommand")
    @Expose
    private String RunCommand;

    /**
    * <p>服务治理配置（开关、类型、Mesh/Istio 等）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ServiceGovernanceConfig")
    @Expose
    private ServiceGovernanceConfig ServiceGovernanceConfig;

    /**
    * <p>是否开启静态 IP</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StaticIpEnabled")
    @Expose
    private Boolean StaticIpEnabled;

    /**
    * <p>DB 中镜像 tag</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TagNameFromDB")
    @Expose
    private String TagNameFromDB;

    /**
    * <p>TSF 内置环境变量名列表（展示用）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TsfDefaultEnvs")
    @Expose
    private String [] TsfDefaultEnvs;

    /**
    * <p>已更新实例数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UpdatedNum")
    @Expose
    private Long UpdatedNum;

    /**
    * <p>数据卷定义列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("VolumeInfoList")
    @Expose
    private VolumeInfo [] VolumeInfoList;

    /**
    * <p>数据卷挂载列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("VolumeMountInfoList")
    @Expose
    private VolumeMountInfo [] VolumeMountInfoList;

    /**
    * <p>生命周期钩子</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LifeCycleHookList")
    @Expose
    private LifeCycleHook [] LifeCycleHookList;

    /**
    * <p>是否特权容器</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PrivilegeContainerEnable")
    @Expose
    private Boolean PrivilegeContainerEnable;

    /**
     * Get <p>部署组id</p> 
     * @return GroupId <p>部署组id</p>
     */
    public String getGroupId() {
        return this.GroupId;
    }

    /**
     * Set <p>部署组id</p>
     * @param GroupId <p>部署组id</p>
     */
    public void setGroupId(String GroupId) {
        this.GroupId = GroupId;
    }

    /**
     * Get <p>分组名称</p> 
     * @return GroupName <p>分组名称</p>
     */
    public String getGroupName() {
        return this.GroupName;
    }

    /**
     * Set <p>分组名称</p>
     * @param GroupName <p>分组名称</p>
     */
    public void setGroupName(String GroupName) {
        this.GroupName = GroupName;
    }

    /**
     * Get <p>实例总数</p> 
     * @return InstanceNum <p>实例总数</p>
     */
    public Long getInstanceNum() {
        return this.InstanceNum;
    }

    /**
     * Set <p>实例总数</p>
     * @param InstanceNum <p>实例总数</p>
     */
    public void setInstanceNum(Long InstanceNum) {
        this.InstanceNum = InstanceNum;
    }

    /**
     * Get <p>已启动实例总数</p> 
     * @return CurrentNum <p>已启动实例总数</p>
     */
    public Long getCurrentNum() {
        return this.CurrentNum;
    }

    /**
     * Set <p>已启动实例总数</p>
     * @param CurrentNum <p>已启动实例总数</p>
     */
    public void setCurrentNum(Long CurrentNum) {
        this.CurrentNum = CurrentNum;
    }

    /**
     * Get <p>镜像server</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Server <p>镜像server</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getServer() {
        return this.Server;
    }

    /**
     * Set <p>镜像server</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Server <p>镜像server</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setServer(String Server) {
        this.Server = Server;
    }

    /**
     * Get <p>无</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Reponame <p>无</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @deprecated
     */
    @Deprecated
    public String getReponame() {
        return this.Reponame;
    }

    /**
     * Set <p>无</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Reponame <p>无</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @deprecated
     */
    @Deprecated
    public void setReponame(String Reponame) {
        this.Reponame = Reponame;
    }

    /**
     * Get <p>镜像版本名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TagName <p>镜像版本名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTagName() {
        return this.TagName;
    }

    /**
     * Set <p>镜像版本名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TagName <p>镜像版本名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTagName(String TagName) {
        this.TagName = TagName;
    }

    /**
     * Get <p>业务容器初始分配的 CPU 核数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CpuRequest <p>业务容器初始分配的 CPU 核数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCpuRequest() {
        return this.CpuRequest;
    }

    /**
     * Set <p>业务容器初始分配的 CPU 核数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CpuRequest <p>业务容器初始分配的 CPU 核数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCpuRequest(String CpuRequest) {
        this.CpuRequest = CpuRequest;
    }

    /**
     * Get <p>业务容器最大分配的 CPU 核数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CpuLimit <p>业务容器最大分配的 CPU 核数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCpuLimit() {
        return this.CpuLimit;
    }

    /**
     * Set <p>业务容器最大分配的 CPU 核数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CpuLimit <p>业务容器最大分配的 CPU 核数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCpuLimit(String CpuLimit) {
        this.CpuLimit = CpuLimit;
    }

    /**
     * Get <p>业务容器初始分配的内存 MiB 数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MemRequest <p>业务容器初始分配的内存 MiB 数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMemRequest() {
        return this.MemRequest;
    }

    /**
     * Set <p>业务容器初始分配的内存 MiB 数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MemRequest <p>业务容器初始分配的内存 MiB 数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMemRequest(String MemRequest) {
        this.MemRequest = MemRequest;
    }

    /**
     * Get <p>业务容器最大分配的内存 MiB 数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MemLimit <p>业务容器最大分配的内存 MiB 数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMemLimit() {
        return this.MemLimit;
    }

    /**
     * Set <p>业务容器最大分配的内存 MiB 数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MemLimit <p>业务容器最大分配的内存 MiB 数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMemLimit(String MemLimit) {
        this.MemLimit = MemLimit;
    }

    /**
     * Get <p>0:公网 1:集群内访问 2：NodePort</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AccessType <p>0:公网 1:集群内访问 2：NodePort</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getAccessType() {
        return this.AccessType;
    }

    /**
     * Set <p>0:公网 1:集群内访问 2：NodePort</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AccessType <p>0:公网 1:集群内访问 2：NodePort</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAccessType(Long AccessType) {
        this.AccessType = AccessType;
    }

    /**
     * Get <p>端口映射</p> 
     * @return ProtocolPorts <p>端口映射</p>
     */
    public ProtocolPort [] getProtocolPorts() {
        return this.ProtocolPorts;
    }

    /**
     * Set <p>端口映射</p>
     * @param ProtocolPorts <p>端口映射</p>
     */
    public void setProtocolPorts(ProtocolPort [] ProtocolPorts) {
        this.ProtocolPorts = ProtocolPorts;
    }

    /**
     * Get <p>更新方式：0:快速更新 1:滚动更新</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UpdateType <p>更新方式：0:快速更新 1:滚动更新</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getUpdateType() {
        return this.UpdateType;
    }

    /**
     * Set <p>更新方式：0:快速更新 1:滚动更新</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UpdateType <p>更新方式：0:快速更新 1:滚动更新</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUpdateType(Long UpdateType) {
        this.UpdateType = UpdateType;
    }

    /**
     * Get <p>更新间隔,单位秒</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UpdateIvl <p>更新间隔,单位秒</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getUpdateIvl() {
        return this.UpdateIvl;
    }

    /**
     * Set <p>更新间隔,单位秒</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UpdateIvl <p>更新间隔,单位秒</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUpdateIvl(Long UpdateIvl) {
        this.UpdateIvl = UpdateIvl;
    }

    /**
     * Get <p>jvm参数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return JvmOpts <p>jvm参数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getJvmOpts() {
        return this.JvmOpts;
    }

    /**
     * Set <p>jvm参数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param JvmOpts <p>jvm参数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setJvmOpts(String JvmOpts) {
        this.JvmOpts = JvmOpts;
    }

    /**
     * Get <p>子网id</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SubnetId <p>子网id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>子网id</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SubnetId <p>子网id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>agent容器初始分配的 CPU 核数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AgentCpuRequest <p>agent容器初始分配的 CPU 核数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAgentCpuRequest() {
        return this.AgentCpuRequest;
    }

    /**
     * Set <p>agent容器初始分配的 CPU 核数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AgentCpuRequest <p>agent容器初始分配的 CPU 核数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAgentCpuRequest(String AgentCpuRequest) {
        this.AgentCpuRequest = AgentCpuRequest;
    }

    /**
     * Get <p>agent容器最大分配的 CPU 核数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AgentCpuLimit <p>agent容器最大分配的 CPU 核数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAgentCpuLimit() {
        return this.AgentCpuLimit;
    }

    /**
     * Set <p>agent容器最大分配的 CPU 核数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AgentCpuLimit <p>agent容器最大分配的 CPU 核数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAgentCpuLimit(String AgentCpuLimit) {
        this.AgentCpuLimit = AgentCpuLimit;
    }

    /**
     * Get <p>agent容器初始分配的内存 MiB 数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AgentMemRequest <p>agent容器初始分配的内存 MiB 数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAgentMemRequest() {
        return this.AgentMemRequest;
    }

    /**
     * Set <p>agent容器初始分配的内存 MiB 数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AgentMemRequest <p>agent容器初始分配的内存 MiB 数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAgentMemRequest(String AgentMemRequest) {
        this.AgentMemRequest = AgentMemRequest;
    }

    /**
     * Get <p>agent容器最大分配的内存 MiB 数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AgentMemLimit <p>agent容器最大分配的内存 MiB 数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAgentMemLimit() {
        return this.AgentMemLimit;
    }

    /**
     * Set <p>agent容器最大分配的内存 MiB 数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AgentMemLimit <p>agent容器最大分配的内存 MiB 数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAgentMemLimit(String AgentMemLimit) {
        this.AgentMemLimit = AgentMemLimit;
    }

    /**
     * Get <p>istioproxy容器初始分配的 CPU 核数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IstioCpuRequest <p>istioproxy容器初始分配的 CPU 核数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getIstioCpuRequest() {
        return this.IstioCpuRequest;
    }

    /**
     * Set <p>istioproxy容器初始分配的 CPU 核数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IstioCpuRequest <p>istioproxy容器初始分配的 CPU 核数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIstioCpuRequest(String IstioCpuRequest) {
        this.IstioCpuRequest = IstioCpuRequest;
    }

    /**
     * Get <p>istioproxy容器最大分配的 CPU 核数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IstioCpuLimit <p>istioproxy容器最大分配的 CPU 核数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getIstioCpuLimit() {
        return this.IstioCpuLimit;
    }

    /**
     * Set <p>istioproxy容器最大分配的 CPU 核数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IstioCpuLimit <p>istioproxy容器最大分配的 CPU 核数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIstioCpuLimit(String IstioCpuLimit) {
        this.IstioCpuLimit = IstioCpuLimit;
    }

    /**
     * Get <p>istioproxy容器初始分配的内存 MiB 数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IstioMemRequest <p>istioproxy容器初始分配的内存 MiB 数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getIstioMemRequest() {
        return this.IstioMemRequest;
    }

    /**
     * Set <p>istioproxy容器初始分配的内存 MiB 数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IstioMemRequest <p>istioproxy容器初始分配的内存 MiB 数，对应 K8S request</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIstioMemRequest(String IstioMemRequest) {
        this.IstioMemRequest = IstioMemRequest;
    }

    /**
     * Get <p>istioproxy容器最大分配的内存 MiB 数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IstioMemLimit <p>istioproxy容器最大分配的内存 MiB 数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getIstioMemLimit() {
        return this.IstioMemLimit;
    }

    /**
     * Set <p>istioproxy容器最大分配的内存 MiB 数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IstioMemLimit <p>istioproxy容器最大分配的内存 MiB 数，对应 K8S limit</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIstioMemLimit(String IstioMemLimit) {
        this.IstioMemLimit = IstioMemLimit;
    }

    /**
     * Get <p>部署组的环境变量数组，这里没有展示 tsf 使用的环境变量，只展示了用户设置的环境变量。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Envs <p>部署组的环境变量数组，这里没有展示 tsf 使用的环境变量，只展示了用户设置的环境变量。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Env [] getEnvs() {
        return this.Envs;
    }

    /**
     * Set <p>部署组的环境变量数组，这里没有展示 tsf 使用的环境变量，只展示了用户设置的环境变量。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Envs <p>部署组的环境变量数组，这里没有展示 tsf 使用的环境变量，只展示了用户设置的环境变量。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEnvs(Env [] Envs) {
        this.Envs = Envs;
    }

    /**
     * Get <p>健康检查配置信息，若不指定该参数，则默认不设置健康检查。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return HealthCheckSettings <p>健康检查配置信息，若不指定该参数，则默认不设置健康检查。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public HealthCheckSettings getHealthCheckSettings() {
        return this.HealthCheckSettings;
    }

    /**
     * Set <p>健康检查配置信息，若不指定该参数，则默认不设置健康检查。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param HealthCheckSettings <p>健康检查配置信息，若不指定该参数，则默认不设置健康检查。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHealthCheckSettings(HealthCheckSettings HealthCheckSettings) {
        this.HealthCheckSettings = HealthCheckSettings;
    }

    /**
     * Get <p>是否部署Agent容器</p> 
     * @return DeployAgent <p>是否部署Agent容器</p>
     */
    public Boolean getDeployAgent() {
        return this.DeployAgent;
    }

    /**
     * Set <p>是否部署Agent容器</p>
     * @param DeployAgent <p>是否部署Agent容器</p>
     */
    public void setDeployAgent(Boolean DeployAgent) {
        this.DeployAgent = DeployAgent;
    }

    /**
     * Get <p>部署组备注</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Alias <p>部署组备注</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAlias() {
        return this.Alias;
    }

    /**
     * Set <p>部署组备注</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Alias <p>部署组备注</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAlias(String Alias) {
        this.Alias = Alias;
    }

    /**
     * Get <p>是否创建 k8s service</p> 
     * @return DisableService <p>是否创建 k8s service</p>
     */
    public Boolean getDisableService() {
        return this.DisableService;
    }

    /**
     * Set <p>是否创建 k8s service</p>
     * @param DisableService <p>是否创建 k8s service</p>
     */
    public void setDisableService(Boolean DisableService) {
        this.DisableService = DisableService;
    }

    /**
     * Get <p>service 是否为 headless 类型</p> 
     * @return HeadlessService <p>service 是否为 headless 类型</p>
     */
    public Boolean getHeadlessService() {
        return this.HeadlessService;
    }

    /**
     * Set <p>service 是否为 headless 类型</p>
     * @param HeadlessService <p>service 是否为 headless 类型</p>
     */
    public void setHeadlessService(Boolean HeadlessService) {
        this.HeadlessService = HeadlessService;
    }

    /**
     * Get <p>TcrRepoInfo值</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TcrRepoInfo <p>TcrRepoInfo值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public TcrRepoInfo getTcrRepoInfo() {
        return this.TcrRepoInfo;
    }

    /**
     * Set <p>TcrRepoInfo值</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TcrRepoInfo <p>TcrRepoInfo值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTcrRepoInfo(TcrRepoInfo TcrRepoInfo) {
        this.TcrRepoInfo = TcrRepoInfo;
    }

    /**
     * Get <p>数据卷信息，数组结构</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return VolumeInfos <p>数据卷信息，数组结构</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public VolumeInfo [] getVolumeInfos() {
        return this.VolumeInfos;
    }

    /**
     * Set <p>数据卷信息，数组结构</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param VolumeInfos <p>数据卷信息，数组结构</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVolumeInfos(VolumeInfo [] VolumeInfos) {
        this.VolumeInfos = VolumeInfos;
    }

    /**
     * Get <p>数据卷挂载信息，list</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return VolumeMountInfos <p>数据卷挂载信息，list</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public VolumeMountInfo [] getVolumeMountInfos() {
        return this.VolumeMountInfos;
    }

    /**
     * Set <p>数据卷挂载信息，list</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param VolumeMountInfos <p>数据卷挂载信息，list</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVolumeMountInfos(VolumeMountInfo [] VolumeMountInfos) {
        this.VolumeMountInfos = VolumeMountInfos;
    }

    /**
     * Get <p>KubeInjectEnable值</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return KubeInjectEnable <p>KubeInjectEnable值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getKubeInjectEnable() {
        return this.KubeInjectEnable;
    }

    /**
     * Set <p>KubeInjectEnable值</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param KubeInjectEnable <p>KubeInjectEnable值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setKubeInjectEnable(Boolean KubeInjectEnable) {
        this.KubeInjectEnable = KubeInjectEnable;
    }

    /**
     * Get <p>仓库类型 (person, tcr)</p> 
     * @return RepoType <p>仓库类型 (person, tcr)</p>
     */
    public String getRepoType() {
        return this.RepoType;
    }

    /**
     * Set <p>仓库类型 (person, tcr)</p>
     * @param RepoType <p>仓库类型 (person, tcr)</p>
     */
    public void setRepoType(String RepoType) {
        this.RepoType = RepoType;
    }

    /**
     * Get <p>预热配置设置</p> 
     * @return WarmupSetting <p>预热配置设置</p>
     */
    public WarmupSetting getWarmupSetting() {
        return this.WarmupSetting;
    }

    /**
     * Set <p>预热配置设置</p>
     * @param WarmupSetting <p>预热配置设置</p>
     */
    public void setWarmupSetting(WarmupSetting WarmupSetting) {
        this.WarmupSetting = WarmupSetting;
    }

    /**
     * Get <p>Envoy网关服务配置</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return GatewayConfig <p>Envoy网关服务配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public GatewayConfig getGatewayConfig() {
        return this.GatewayConfig;
    }

    /**
     * Set <p>Envoy网关服务配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param GatewayConfig <p>Envoy网关服务配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGatewayConfig(GatewayConfig GatewayConfig) {
        this.GatewayConfig = GatewayConfig;
    }

    /**
     * Get <p>容器名称</p> 
     * @return ContainerName <p>容器名称</p>
     */
    public String getContainerName() {
        return this.ContainerName;
    }

    /**
     * Set <p>容器名称</p>
     * @param ContainerName <p>容器名称</p>
     */
    public void setContainerName(String ContainerName) {
        this.ContainerName = ContainerName;
    }

    /**
     * Get <p>附加容器列表</p> 
     * @return AdditionalContainerList <p>附加容器列表</p>
     */
    public GroupContainerInfo [] getAdditionalContainerList() {
        return this.AdditionalContainerList;
    }

    /**
     * Set <p>附加容器列表</p>
     * @param AdditionalContainerList <p>附加容器列表</p>
     */
    public void setAdditionalContainerList(GroupContainerInfo [] AdditionalContainerList) {
        this.AdditionalContainerList = AdditionalContainerList;
    }

    /**
     * Get <p>内部容器列表</p> 
     * @return InternalContainerList <p>内部容器列表</p>
     */
    public GroupContainerInfo [] getInternalContainerList() {
        return this.InternalContainerList;
    }

    /**
     * Set <p>内部容器列表</p>
     * @param InternalContainerList <p>内部容器列表</p>
     */
    public void setInternalContainerList(GroupContainerInfo [] InternalContainerList) {
        this.InternalContainerList = InternalContainerList;
    }

    /**
     * Get <p>service列表</p> 
     * @return ServiceSettingList <p>service列表</p>
     */
    public ServiceSetting [] getServiceSettingList() {
        return this.ServiceSettingList;
    }

    /**
     * Set <p>service列表</p>
     * @param ServiceSettingList <p>service列表</p>
     */
    public void setServiceSettingList(ServiceSetting [] ServiceSettingList) {
        this.ServiceSettingList = ServiceSettingList;
    }

    /**
     * Get <p>mesh版本选择</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MeshSidecarVersion <p>mesh版本选择</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMeshSidecarVersion() {
        return this.MeshSidecarVersion;
    }

    /**
     * Set <p>mesh版本选择</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MeshSidecarVersion <p>mesh版本选择</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMeshSidecarVersion(String MeshSidecarVersion) {
        this.MeshSidecarVersion = MeshSidecarVersion;
    }

    /**
     * Get <p>工作负载类型</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ContainerKind <p>工作负载类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getContainerKind() {
        return this.ContainerKind;
    }

    /**
     * Set <p>工作负载类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ContainerKind <p>工作负载类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setContainerKind(String ContainerKind) {
        this.ContainerKind = ContainerKind;
    }

    /**
     * Get <p>容器平台集群 ID；空则回落为 ClusterId</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CpClusterId <p>容器平台集群 ID；空则回落为 ClusterId</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCpClusterId() {
        return this.CpClusterId;
    }

    /**
     * Set <p>容器平台集群 ID；空则回落为 ClusterId</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CpClusterId <p>容器平台集群 ID；空则回落为 ClusterId</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCpClusterId(String CpClusterId) {
        this.CpClusterId = CpClusterId;
    }

    /**
     * Get <p>部署描述</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DeployDesc <p>部署描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDeployDesc() {
        return this.DeployDesc;
    }

    /**
     * Set <p>部署描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DeployDesc <p>部署描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDeployDesc(String DeployDesc) {
        this.DeployDesc = DeployDesc;
    }

    /**
     * Get <p>镜像拉取 Secret 名称列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ImagePullSecretList <p>镜像拉取 Secret 名称列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getImagePullSecretList() {
        return this.ImagePullSecretList;
    }

    /**
     * Set <p>镜像拉取 Secret 名称列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ImagePullSecretList <p>镜像拉取 Secret 名称列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setImagePullSecretList(String [] ImagePullSecretList) {
        this.ImagePullSecretList = ImagePullSecretList;
    }

    /**
     * Get <p>实际使用的 K8s 命名空间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return K8sNamespaceName <p>实际使用的 K8s 命名空间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getK8sNamespaceName() {
        return this.K8sNamespaceName;
    }

    /**
     * Set <p>实际使用的 K8s 命名空间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param K8sNamespaceName <p>实际使用的 K8s 命名空间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setK8sNamespaceName(String K8sNamespaceName) {
        this.K8sNamespaceName = K8sNamespaceName;
    }

    /**
     * Get <p>可观测配置（agent 资源、业务日志配置等）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ObservabilityConfig <p>可观测配置（agent 资源、业务日志配置等）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ObservabilityConfig getObservabilityConfig() {
        return this.ObservabilityConfig;
    }

    /**
     * Set <p>可观测配置（agent 资源、业务日志配置等）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ObservabilityConfig <p>可观测配置（agent 资源、业务日志配置等）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setObservabilityConfig(ObservabilityConfig ObservabilityConfig) {
        this.ObservabilityConfig = ObservabilityConfig;
    }

    /**
     * Get <p>StatefulSet 滚动更新 partition</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Partition <p>StatefulSet 滚动更新 partition</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getPartition() {
        return this.Partition;
    }

    /**
     * Set <p>StatefulSet 滚动更新 partition</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Partition <p>StatefulSet 滚动更新 partition</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPartition(Long Partition) {
        this.Partition = Partition;
    }

    /**
     * Get <p>StatefulSet Pod 管理策略</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PodManagementPolicyType <p>StatefulSet Pod 管理策略</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPodManagementPolicyType() {
        return this.PodManagementPolicyType;
    }

    /**
     * Set <p>StatefulSet Pod 管理策略</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PodManagementPolicyType <p>StatefulSet Pod 管理策略</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPodManagementPolicyType(String PodManagementPolicyType) {
        this.PodManagementPolicyType = PodManagementPolicyType;
    }

    /**
     * Get <p>DB 中镜像仓库名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RepoNameFromDB <p>DB 中镜像仓库名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getRepoNameFromDB() {
        return this.RepoNameFromDB;
    }

    /**
     * Set <p>DB 中镜像仓库名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param RepoNameFromDB <p>DB 中镜像仓库名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRepoNameFromDB(String RepoNameFromDB) {
        this.RepoNameFromDB = RepoNameFromDB;
    }

    /**
     * Get <p>Pod 重启策略</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RestartPolicy <p>Pod 重启策略</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getRestartPolicy() {
        return this.RestartPolicy;
    }

    /**
     * Set <p>Pod 重启策略</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param RestartPolicy <p>Pod 重启策略</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRestartPolicy(String RestartPolicy) {
        this.RestartPolicy = RestartPolicy;
    }

    /**
     * Get <p>容器启动参数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RunArg <p>容器启动参数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getRunArg() {
        return this.RunArg;
    }

    /**
     * Set <p>容器启动参数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param RunArg <p>容器启动参数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRunArg(String RunArg) {
        this.RunArg = RunArg;
    }

    /**
     * Get <p>容器启动命令</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RunCommand <p>容器启动命令</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getRunCommand() {
        return this.RunCommand;
    }

    /**
     * Set <p>容器启动命令</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param RunCommand <p>容器启动命令</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRunCommand(String RunCommand) {
        this.RunCommand = RunCommand;
    }

    /**
     * Get <p>服务治理配置（开关、类型、Mesh/Istio 等）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ServiceGovernanceConfig <p>服务治理配置（开关、类型、Mesh/Istio 等）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ServiceGovernanceConfig getServiceGovernanceConfig() {
        return this.ServiceGovernanceConfig;
    }

    /**
     * Set <p>服务治理配置（开关、类型、Mesh/Istio 等）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ServiceGovernanceConfig <p>服务治理配置（开关、类型、Mesh/Istio 等）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setServiceGovernanceConfig(ServiceGovernanceConfig ServiceGovernanceConfig) {
        this.ServiceGovernanceConfig = ServiceGovernanceConfig;
    }

    /**
     * Get <p>是否开启静态 IP</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StaticIpEnabled <p>是否开启静态 IP</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getStaticIpEnabled() {
        return this.StaticIpEnabled;
    }

    /**
     * Set <p>是否开启静态 IP</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StaticIpEnabled <p>是否开启静态 IP</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStaticIpEnabled(Boolean StaticIpEnabled) {
        this.StaticIpEnabled = StaticIpEnabled;
    }

    /**
     * Get <p>DB 中镜像 tag</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TagNameFromDB <p>DB 中镜像 tag</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTagNameFromDB() {
        return this.TagNameFromDB;
    }

    /**
     * Set <p>DB 中镜像 tag</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TagNameFromDB <p>DB 中镜像 tag</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTagNameFromDB(String TagNameFromDB) {
        this.TagNameFromDB = TagNameFromDB;
    }

    /**
     * Get <p>TSF 内置环境变量名列表（展示用）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TsfDefaultEnvs <p>TSF 内置环境变量名列表（展示用）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getTsfDefaultEnvs() {
        return this.TsfDefaultEnvs;
    }

    /**
     * Set <p>TSF 内置环境变量名列表（展示用）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TsfDefaultEnvs <p>TSF 内置环境变量名列表（展示用）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTsfDefaultEnvs(String [] TsfDefaultEnvs) {
        this.TsfDefaultEnvs = TsfDefaultEnvs;
    }

    /**
     * Get <p>已更新实例数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UpdatedNum <p>已更新实例数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getUpdatedNum() {
        return this.UpdatedNum;
    }

    /**
     * Set <p>已更新实例数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UpdatedNum <p>已更新实例数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUpdatedNum(Long UpdatedNum) {
        this.UpdatedNum = UpdatedNum;
    }

    /**
     * Get <p>数据卷定义列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return VolumeInfoList <p>数据卷定义列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public VolumeInfo [] getVolumeInfoList() {
        return this.VolumeInfoList;
    }

    /**
     * Set <p>数据卷定义列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param VolumeInfoList <p>数据卷定义列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVolumeInfoList(VolumeInfo [] VolumeInfoList) {
        this.VolumeInfoList = VolumeInfoList;
    }

    /**
     * Get <p>数据卷挂载列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return VolumeMountInfoList <p>数据卷挂载列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public VolumeMountInfo [] getVolumeMountInfoList() {
        return this.VolumeMountInfoList;
    }

    /**
     * Set <p>数据卷挂载列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param VolumeMountInfoList <p>数据卷挂载列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVolumeMountInfoList(VolumeMountInfo [] VolumeMountInfoList) {
        this.VolumeMountInfoList = VolumeMountInfoList;
    }

    /**
     * Get <p>生命周期钩子</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LifeCycleHookList <p>生命周期钩子</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public LifeCycleHook [] getLifeCycleHookList() {
        return this.LifeCycleHookList;
    }

    /**
     * Set <p>生命周期钩子</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LifeCycleHookList <p>生命周期钩子</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLifeCycleHookList(LifeCycleHook [] LifeCycleHookList) {
        this.LifeCycleHookList = LifeCycleHookList;
    }

    /**
     * Get <p>是否特权容器</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PrivilegeContainerEnable <p>是否特权容器</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getPrivilegeContainerEnable() {
        return this.PrivilegeContainerEnable;
    }

    /**
     * Set <p>是否特权容器</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PrivilegeContainerEnable <p>是否特权容器</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPrivilegeContainerEnable(Boolean PrivilegeContainerEnable) {
        this.PrivilegeContainerEnable = PrivilegeContainerEnable;
    }

    public ContainerGroupDeploy() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ContainerGroupDeploy(ContainerGroupDeploy source) {
        if (source.GroupId != null) {
            this.GroupId = new String(source.GroupId);
        }
        if (source.GroupName != null) {
            this.GroupName = new String(source.GroupName);
        }
        if (source.InstanceNum != null) {
            this.InstanceNum = new Long(source.InstanceNum);
        }
        if (source.CurrentNum != null) {
            this.CurrentNum = new Long(source.CurrentNum);
        }
        if (source.Server != null) {
            this.Server = new String(source.Server);
        }
        if (source.Reponame != null) {
            this.Reponame = new String(source.Reponame);
        }
        if (source.TagName != null) {
            this.TagName = new String(source.TagName);
        }
        if (source.CpuRequest != null) {
            this.CpuRequest = new String(source.CpuRequest);
        }
        if (source.CpuLimit != null) {
            this.CpuLimit = new String(source.CpuLimit);
        }
        if (source.MemRequest != null) {
            this.MemRequest = new String(source.MemRequest);
        }
        if (source.MemLimit != null) {
            this.MemLimit = new String(source.MemLimit);
        }
        if (source.AccessType != null) {
            this.AccessType = new Long(source.AccessType);
        }
        if (source.ProtocolPorts != null) {
            this.ProtocolPorts = new ProtocolPort[source.ProtocolPorts.length];
            for (int i = 0; i < source.ProtocolPorts.length; i++) {
                this.ProtocolPorts[i] = new ProtocolPort(source.ProtocolPorts[i]);
            }
        }
        if (source.UpdateType != null) {
            this.UpdateType = new Long(source.UpdateType);
        }
        if (source.UpdateIvl != null) {
            this.UpdateIvl = new Long(source.UpdateIvl);
        }
        if (source.JvmOpts != null) {
            this.JvmOpts = new String(source.JvmOpts);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.AgentCpuRequest != null) {
            this.AgentCpuRequest = new String(source.AgentCpuRequest);
        }
        if (source.AgentCpuLimit != null) {
            this.AgentCpuLimit = new String(source.AgentCpuLimit);
        }
        if (source.AgentMemRequest != null) {
            this.AgentMemRequest = new String(source.AgentMemRequest);
        }
        if (source.AgentMemLimit != null) {
            this.AgentMemLimit = new String(source.AgentMemLimit);
        }
        if (source.IstioCpuRequest != null) {
            this.IstioCpuRequest = new String(source.IstioCpuRequest);
        }
        if (source.IstioCpuLimit != null) {
            this.IstioCpuLimit = new String(source.IstioCpuLimit);
        }
        if (source.IstioMemRequest != null) {
            this.IstioMemRequest = new String(source.IstioMemRequest);
        }
        if (source.IstioMemLimit != null) {
            this.IstioMemLimit = new String(source.IstioMemLimit);
        }
        if (source.Envs != null) {
            this.Envs = new Env[source.Envs.length];
            for (int i = 0; i < source.Envs.length; i++) {
                this.Envs[i] = new Env(source.Envs[i]);
            }
        }
        if (source.HealthCheckSettings != null) {
            this.HealthCheckSettings = new HealthCheckSettings(source.HealthCheckSettings);
        }
        if (source.DeployAgent != null) {
            this.DeployAgent = new Boolean(source.DeployAgent);
        }
        if (source.Alias != null) {
            this.Alias = new String(source.Alias);
        }
        if (source.DisableService != null) {
            this.DisableService = new Boolean(source.DisableService);
        }
        if (source.HeadlessService != null) {
            this.HeadlessService = new Boolean(source.HeadlessService);
        }
        if (source.TcrRepoInfo != null) {
            this.TcrRepoInfo = new TcrRepoInfo(source.TcrRepoInfo);
        }
        if (source.VolumeInfos != null) {
            this.VolumeInfos = new VolumeInfo[source.VolumeInfos.length];
            for (int i = 0; i < source.VolumeInfos.length; i++) {
                this.VolumeInfos[i] = new VolumeInfo(source.VolumeInfos[i]);
            }
        }
        if (source.VolumeMountInfos != null) {
            this.VolumeMountInfos = new VolumeMountInfo[source.VolumeMountInfos.length];
            for (int i = 0; i < source.VolumeMountInfos.length; i++) {
                this.VolumeMountInfos[i] = new VolumeMountInfo(source.VolumeMountInfos[i]);
            }
        }
        if (source.KubeInjectEnable != null) {
            this.KubeInjectEnable = new Boolean(source.KubeInjectEnable);
        }
        if (source.RepoType != null) {
            this.RepoType = new String(source.RepoType);
        }
        if (source.WarmupSetting != null) {
            this.WarmupSetting = new WarmupSetting(source.WarmupSetting);
        }
        if (source.GatewayConfig != null) {
            this.GatewayConfig = new GatewayConfig(source.GatewayConfig);
        }
        if (source.ContainerName != null) {
            this.ContainerName = new String(source.ContainerName);
        }
        if (source.AdditionalContainerList != null) {
            this.AdditionalContainerList = new GroupContainerInfo[source.AdditionalContainerList.length];
            for (int i = 0; i < source.AdditionalContainerList.length; i++) {
                this.AdditionalContainerList[i] = new GroupContainerInfo(source.AdditionalContainerList[i]);
            }
        }
        if (source.InternalContainerList != null) {
            this.InternalContainerList = new GroupContainerInfo[source.InternalContainerList.length];
            for (int i = 0; i < source.InternalContainerList.length; i++) {
                this.InternalContainerList[i] = new GroupContainerInfo(source.InternalContainerList[i]);
            }
        }
        if (source.ServiceSettingList != null) {
            this.ServiceSettingList = new ServiceSetting[source.ServiceSettingList.length];
            for (int i = 0; i < source.ServiceSettingList.length; i++) {
                this.ServiceSettingList[i] = new ServiceSetting(source.ServiceSettingList[i]);
            }
        }
        if (source.MeshSidecarVersion != null) {
            this.MeshSidecarVersion = new String(source.MeshSidecarVersion);
        }
        if (source.ContainerKind != null) {
            this.ContainerKind = new String(source.ContainerKind);
        }
        if (source.CpClusterId != null) {
            this.CpClusterId = new String(source.CpClusterId);
        }
        if (source.DeployDesc != null) {
            this.DeployDesc = new String(source.DeployDesc);
        }
        if (source.ImagePullSecretList != null) {
            this.ImagePullSecretList = new String[source.ImagePullSecretList.length];
            for (int i = 0; i < source.ImagePullSecretList.length; i++) {
                this.ImagePullSecretList[i] = new String(source.ImagePullSecretList[i]);
            }
        }
        if (source.K8sNamespaceName != null) {
            this.K8sNamespaceName = new String(source.K8sNamespaceName);
        }
        if (source.ObservabilityConfig != null) {
            this.ObservabilityConfig = new ObservabilityConfig(source.ObservabilityConfig);
        }
        if (source.Partition != null) {
            this.Partition = new Long(source.Partition);
        }
        if (source.PodManagementPolicyType != null) {
            this.PodManagementPolicyType = new String(source.PodManagementPolicyType);
        }
        if (source.RepoNameFromDB != null) {
            this.RepoNameFromDB = new String(source.RepoNameFromDB);
        }
        if (source.RestartPolicy != null) {
            this.RestartPolicy = new String(source.RestartPolicy);
        }
        if (source.RunArg != null) {
            this.RunArg = new String(source.RunArg);
        }
        if (source.RunCommand != null) {
            this.RunCommand = new String(source.RunCommand);
        }
        if (source.ServiceGovernanceConfig != null) {
            this.ServiceGovernanceConfig = new ServiceGovernanceConfig(source.ServiceGovernanceConfig);
        }
        if (source.StaticIpEnabled != null) {
            this.StaticIpEnabled = new Boolean(source.StaticIpEnabled);
        }
        if (source.TagNameFromDB != null) {
            this.TagNameFromDB = new String(source.TagNameFromDB);
        }
        if (source.TsfDefaultEnvs != null) {
            this.TsfDefaultEnvs = new String[source.TsfDefaultEnvs.length];
            for (int i = 0; i < source.TsfDefaultEnvs.length; i++) {
                this.TsfDefaultEnvs[i] = new String(source.TsfDefaultEnvs[i]);
            }
        }
        if (source.UpdatedNum != null) {
            this.UpdatedNum = new Long(source.UpdatedNum);
        }
        if (source.VolumeInfoList != null) {
            this.VolumeInfoList = new VolumeInfo[source.VolumeInfoList.length];
            for (int i = 0; i < source.VolumeInfoList.length; i++) {
                this.VolumeInfoList[i] = new VolumeInfo(source.VolumeInfoList[i]);
            }
        }
        if (source.VolumeMountInfoList != null) {
            this.VolumeMountInfoList = new VolumeMountInfo[source.VolumeMountInfoList.length];
            for (int i = 0; i < source.VolumeMountInfoList.length; i++) {
                this.VolumeMountInfoList[i] = new VolumeMountInfo(source.VolumeMountInfoList[i]);
            }
        }
        if (source.LifeCycleHookList != null) {
            this.LifeCycleHookList = new LifeCycleHook[source.LifeCycleHookList.length];
            for (int i = 0; i < source.LifeCycleHookList.length; i++) {
                this.LifeCycleHookList[i] = new LifeCycleHook(source.LifeCycleHookList[i]);
            }
        }
        if (source.PrivilegeContainerEnable != null) {
            this.PrivilegeContainerEnable = new Boolean(source.PrivilegeContainerEnable);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GroupId", this.GroupId);
        this.setParamSimple(map, prefix + "GroupName", this.GroupName);
        this.setParamSimple(map, prefix + "InstanceNum", this.InstanceNum);
        this.setParamSimple(map, prefix + "CurrentNum", this.CurrentNum);
        this.setParamSimple(map, prefix + "Server", this.Server);
        this.setParamSimple(map, prefix + "Reponame", this.Reponame);
        this.setParamSimple(map, prefix + "TagName", this.TagName);
        this.setParamSimple(map, prefix + "CpuRequest", this.CpuRequest);
        this.setParamSimple(map, prefix + "CpuLimit", this.CpuLimit);
        this.setParamSimple(map, prefix + "MemRequest", this.MemRequest);
        this.setParamSimple(map, prefix + "MemLimit", this.MemLimit);
        this.setParamSimple(map, prefix + "AccessType", this.AccessType);
        this.setParamArrayObj(map, prefix + "ProtocolPorts.", this.ProtocolPorts);
        this.setParamSimple(map, prefix + "UpdateType", this.UpdateType);
        this.setParamSimple(map, prefix + "UpdateIvl", this.UpdateIvl);
        this.setParamSimple(map, prefix + "JvmOpts", this.JvmOpts);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "AgentCpuRequest", this.AgentCpuRequest);
        this.setParamSimple(map, prefix + "AgentCpuLimit", this.AgentCpuLimit);
        this.setParamSimple(map, prefix + "AgentMemRequest", this.AgentMemRequest);
        this.setParamSimple(map, prefix + "AgentMemLimit", this.AgentMemLimit);
        this.setParamSimple(map, prefix + "IstioCpuRequest", this.IstioCpuRequest);
        this.setParamSimple(map, prefix + "IstioCpuLimit", this.IstioCpuLimit);
        this.setParamSimple(map, prefix + "IstioMemRequest", this.IstioMemRequest);
        this.setParamSimple(map, prefix + "IstioMemLimit", this.IstioMemLimit);
        this.setParamArrayObj(map, prefix + "Envs.", this.Envs);
        this.setParamObj(map, prefix + "HealthCheckSettings.", this.HealthCheckSettings);
        this.setParamSimple(map, prefix + "DeployAgent", this.DeployAgent);
        this.setParamSimple(map, prefix + "Alias", this.Alias);
        this.setParamSimple(map, prefix + "DisableService", this.DisableService);
        this.setParamSimple(map, prefix + "HeadlessService", this.HeadlessService);
        this.setParamObj(map, prefix + "TcrRepoInfo.", this.TcrRepoInfo);
        this.setParamArrayObj(map, prefix + "VolumeInfos.", this.VolumeInfos);
        this.setParamArrayObj(map, prefix + "VolumeMountInfos.", this.VolumeMountInfos);
        this.setParamSimple(map, prefix + "KubeInjectEnable", this.KubeInjectEnable);
        this.setParamSimple(map, prefix + "RepoType", this.RepoType);
        this.setParamObj(map, prefix + "WarmupSetting.", this.WarmupSetting);
        this.setParamObj(map, prefix + "GatewayConfig.", this.GatewayConfig);
        this.setParamSimple(map, prefix + "ContainerName", this.ContainerName);
        this.setParamArrayObj(map, prefix + "AdditionalContainerList.", this.AdditionalContainerList);
        this.setParamArrayObj(map, prefix + "InternalContainerList.", this.InternalContainerList);
        this.setParamArrayObj(map, prefix + "ServiceSettingList.", this.ServiceSettingList);
        this.setParamSimple(map, prefix + "MeshSidecarVersion", this.MeshSidecarVersion);
        this.setParamSimple(map, prefix + "ContainerKind", this.ContainerKind);
        this.setParamSimple(map, prefix + "CpClusterId", this.CpClusterId);
        this.setParamSimple(map, prefix + "DeployDesc", this.DeployDesc);
        this.setParamArraySimple(map, prefix + "ImagePullSecretList.", this.ImagePullSecretList);
        this.setParamSimple(map, prefix + "K8sNamespaceName", this.K8sNamespaceName);
        this.setParamObj(map, prefix + "ObservabilityConfig.", this.ObservabilityConfig);
        this.setParamSimple(map, prefix + "Partition", this.Partition);
        this.setParamSimple(map, prefix + "PodManagementPolicyType", this.PodManagementPolicyType);
        this.setParamSimple(map, prefix + "RepoNameFromDB", this.RepoNameFromDB);
        this.setParamSimple(map, prefix + "RestartPolicy", this.RestartPolicy);
        this.setParamSimple(map, prefix + "RunArg", this.RunArg);
        this.setParamSimple(map, prefix + "RunCommand", this.RunCommand);
        this.setParamObj(map, prefix + "ServiceGovernanceConfig.", this.ServiceGovernanceConfig);
        this.setParamSimple(map, prefix + "StaticIpEnabled", this.StaticIpEnabled);
        this.setParamSimple(map, prefix + "TagNameFromDB", this.TagNameFromDB);
        this.setParamArraySimple(map, prefix + "TsfDefaultEnvs.", this.TsfDefaultEnvs);
        this.setParamSimple(map, prefix + "UpdatedNum", this.UpdatedNum);
        this.setParamArrayObj(map, prefix + "VolumeInfoList.", this.VolumeInfoList);
        this.setParamArrayObj(map, prefix + "VolumeMountInfoList.", this.VolumeMountInfoList);
        this.setParamArrayObj(map, prefix + "LifeCycleHookList.", this.LifeCycleHookList);
        this.setParamSimple(map, prefix + "PrivilegeContainerEnable", this.PrivilegeContainerEnable);

    }
}

