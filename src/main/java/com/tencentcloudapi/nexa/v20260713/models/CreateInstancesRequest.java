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
package com.tencentcloudapi.nexa.v20260713.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateInstancesRequest extends AbstractModel {

    /**
    * <p>实例所属私有网络ID，如 vpc-qiw9x3c7。必填，须为 Region 下已存在的私有网络，且与 SubnetId 同属一个 VPC。</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>实例所属子网ID，如 subnet-fqjveegs。必填，须属于 VpcId 指定的私有网络，且其可用区覆盖 Zone 或 Zones 中的可用区。</p>
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>实例数据库引擎（Nexa runtime 组件）的 CPU 核数，单位：核。必填，须为大于 0 的整数；与 Memory 的组合必须是 DescribeSpecs（Engine=Nexa）返回的售卖档位之一，否则返回 InvalidParameterValue.Spec。</p>
    */
    @SerializedName("Cpu")
    @Expose
    private Long Cpu;

    /**
    * <p>实例数据库引擎的内存大小，单位：GB。必填，须为大于 0 的整数；与 Cpu 的组合必须是 DescribeSpecs（Engine=Nexa）返回的售卖档位之一，否则返回 InvalidParameterValue.Spec。</p>
    */
    @SerializedName("Memory")
    @Expose
    private Long Memory;

    /**
    * <p>实例数据库引擎的磁盘容量，单位：GB。必填，须为大于 0 的整数，并落在该档位的磁盘上下限（DescribeSpecs 返回的 DiskMin～DiskMax）之间。</p>
    */
    @SerializedName("DiskSize")
    @Expose
    private Long DiskSize;

    /**
    * <p>实例数据库引擎的磁盘类型。必填，取值：CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘、LOCAL_SSD-本地SSD盘，传入其他值返回 InvalidParameterValue。注意：DescribeSaleInfo 返回的 DiskTypes 可能包含 CLOUD_PREMIUM，本接口当前不接受该盘型</p>
    */
    @SerializedName("DiskType")
    @Expose
    private String DiskType;

    /**
    * <p>实例名称，长度 0-64 个字符。不传或传空字符串时，默认取本次生成的实例ID（tdsqlnexa- 开头）。</p>
    */
    @SerializedName("InstanceName")
    @Expose
    private String InstanceName;

    /**
    * <p>主可用区，如 ap-guangzhou-7。与 Zones 至少传一个，两者同时传入时以 Zones 为准；须为 Region 下已开放售卖的可用区（见 DescribeSaleInfo），否则返回 InvalidParameterValue.Zone。</p>
    */
    @SerializedName("Zone")
    @Expose
    private String Zone;

    /**
    * <p>可用区列表，1-3 个元素，元素不可重复，须与 Region 同地域。首元素为主可用区，各组件的多副本按顺序轮询均分到这些可用区。与 Zone 至少传一个，同时传入时以本字段为准；超过 3 个或含重复值返回 InvalidParameterValue.Zone。高可用版（DeployMode=HighAvailability）建议传入多个可用区以获得跨可用区容灾。</p>
    */
    @SerializedName("Zones")
    @Expose
    private String [] Zones;

    /**
    * <p>Nexa 数据面（runtime）节点数，单位：个，默认 1，最小 1。管控组件 catalog 的副本数由 DeployMode 决定（高可用版 3、单节点版 1），不取本字段。</p>
    */
    @SerializedName("NodeCount")
    @Expose
    private Long NodeCount;

    /**
    * <p>实例 root 账号密码，长度 8-64 位，须同时包含大写字母、小写字母、数字和特殊字符（如 !@#&*_+-）；不能包含空白字符，也不能包含 % $ = 三个字符（连接串与格式串场景会被转义或截断）。不传时由系统随机生成并加密保存。不符合规则返回 InvalidParameterValue.AdminPassword。</p>
    */
    @SerializedName("AdminPassword")
    @Expose
    private String AdminPassword;

    /**
    * <p>创建数量，默认 1，取值 1-100（超出范围按参数校验失败返回 InvalidParameterValue）。注意：当前实现只按第一个实例创建记录并启动创建流程，返回值中其余实例ID不会被真正创建，请固定传 1。</p>
    */
    @SerializedName("GoodsNum")
    @Expose
    private Long GoodsNum;

    /**
    * <p>服务端口，当前版本不生效：端口由创建流程固定分配（MySQL 协议业务端口为 3306），本字段不参与创建。</p>
    */
    @SerializedName("Port")
    @Expose
    private Long Port;

    /**
    * <p>内核版本号，如 1.2507.1.0，可通过 DescribeVersions 查询可选版本。不传时自动选取该产品最新启用的版本；传入的版本不存在或未启用时返回 InvalidParameterValue.KernelVersion。</p>
    */
    @SerializedName("KernelVersion")
    @Expose
    private String KernelVersion;

    /**
    * <p>可用性配置，取值：HighAvailability-高可用版（管控组件 3 副本）、SingleNode-单节点版（管控组件 1 副本）。不传默认 SingleNode，传入其他值返回 InvalidParameterValue。</p>
    */
    @SerializedName("DeployMode")
    @Expose
    private String DeployMode;

    /**
    * <p>是否启用 Nexa 数据面引擎（AS 组件），不传默认 true。为 false 时不创建 Nexa 引擎及其管控组件，此时 Cpu、Memory 也不再用于匹配 Nexa 售卖规格。</p>
    */
    @SerializedName("EnableNexa")
    @Expose
    private Boolean EnableNexa;

    /**
    * <p>搜索引擎规格，不传则不启用。传入后按 SearchSpec 创建 searchmaster、search 组件，可选 SearchDashboard；Cpu 与 Memory 须命中 DescribeSpecs（Engine=Search）返回的档位。</p>
    */
    @SerializedName("Search")
    @Expose
    private SearchSpec Search;

    /**
    * <p>分析引擎规格，不传则不启用。传入后创建 analysiscatalog 与 sqle 组件；TDE 透明数据加密开关在本结构的 EnableEncryption 中。</p>
    */
    @SerializedName("Analysis")
    @Expose
    private AnalysisSpec Analysis;

    /**
    * <p>宽表引擎规格，不传则不启用。启用时由 Nexa 代持创建外部 TDSQL-B 集群（用户不感知该集群），规格与盘型按上游档位目录校验，NodeCount 须与 DeployMode 匹配，不合法返回 InvalidParameterValue.Spec。</p>
    */
    @SerializedName("WideTable")
    @Expose
    private WideTableSpec WideTable;

    /**
    * <p>NTS 传输服务规格，不传则不启用。ntsmaster 固定 2 节点，NodeCount 作为 nts 组件的节点数，Cpu 与 Memory 由两个组件共用。</p>
    */
    @SerializedName("NTS")
    @Expose
    private NTSSpec NTS;

    /**
    * <p>是否启用 GooseFS 缓存加速，默认 false。创建时据此从 COS 资源池分配桶：启用时只匹配已配置 GooseFS 的桶，未启用时只匹配未配置 GooseFS 的桶。</p>
    */
    @SerializedName("EnableGooseFS")
    @Expose
    private Boolean EnableGooseFS;

    /**
    * <p>AI 计算引擎（MCE Ray 算力底座）购买选项，不传则不开通。开通作为创建流程的阻塞子步骤，实例需等 AI 引擎就绪后才置为 running，开通失败实例进入 blocked。</p>
    */
    @SerializedName("AiEngine")
    @Expose
    private AiEngineSpec AiEngine;

    /**
     * Get <p>实例所属私有网络ID，如 vpc-qiw9x3c7。必填，须为 Region 下已存在的私有网络，且与 SubnetId 同属一个 VPC。</p> 
     * @return VpcId <p>实例所属私有网络ID，如 vpc-qiw9x3c7。必填，须为 Region 下已存在的私有网络，且与 SubnetId 同属一个 VPC。</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>实例所属私有网络ID，如 vpc-qiw9x3c7。必填，须为 Region 下已存在的私有网络，且与 SubnetId 同属一个 VPC。</p>
     * @param VpcId <p>实例所属私有网络ID，如 vpc-qiw9x3c7。必填，须为 Region 下已存在的私有网络，且与 SubnetId 同属一个 VPC。</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>实例所属子网ID，如 subnet-fqjveegs。必填，须属于 VpcId 指定的私有网络，且其可用区覆盖 Zone 或 Zones 中的可用区。</p> 
     * @return SubnetId <p>实例所属子网ID，如 subnet-fqjveegs。必填，须属于 VpcId 指定的私有网络，且其可用区覆盖 Zone 或 Zones 中的可用区。</p>
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>实例所属子网ID，如 subnet-fqjveegs。必填，须属于 VpcId 指定的私有网络，且其可用区覆盖 Zone 或 Zones 中的可用区。</p>
     * @param SubnetId <p>实例所属子网ID，如 subnet-fqjveegs。必填，须属于 VpcId 指定的私有网络，且其可用区覆盖 Zone 或 Zones 中的可用区。</p>
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>实例数据库引擎（Nexa runtime 组件）的 CPU 核数，单位：核。必填，须为大于 0 的整数；与 Memory 的组合必须是 DescribeSpecs（Engine=Nexa）返回的售卖档位之一，否则返回 InvalidParameterValue.Spec。</p> 
     * @return Cpu <p>实例数据库引擎（Nexa runtime 组件）的 CPU 核数，单位：核。必填，须为大于 0 的整数；与 Memory 的组合必须是 DescribeSpecs（Engine=Nexa）返回的售卖档位之一，否则返回 InvalidParameterValue.Spec。</p>
     */
    public Long getCpu() {
        return this.Cpu;
    }

    /**
     * Set <p>实例数据库引擎（Nexa runtime 组件）的 CPU 核数，单位：核。必填，须为大于 0 的整数；与 Memory 的组合必须是 DescribeSpecs（Engine=Nexa）返回的售卖档位之一，否则返回 InvalidParameterValue.Spec。</p>
     * @param Cpu <p>实例数据库引擎（Nexa runtime 组件）的 CPU 核数，单位：核。必填，须为大于 0 的整数；与 Memory 的组合必须是 DescribeSpecs（Engine=Nexa）返回的售卖档位之一，否则返回 InvalidParameterValue.Spec。</p>
     */
    public void setCpu(Long Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get <p>实例数据库引擎的内存大小，单位：GB。必填，须为大于 0 的整数；与 Cpu 的组合必须是 DescribeSpecs（Engine=Nexa）返回的售卖档位之一，否则返回 InvalidParameterValue.Spec。</p> 
     * @return Memory <p>实例数据库引擎的内存大小，单位：GB。必填，须为大于 0 的整数；与 Cpu 的组合必须是 DescribeSpecs（Engine=Nexa）返回的售卖档位之一，否则返回 InvalidParameterValue.Spec。</p>
     */
    public Long getMemory() {
        return this.Memory;
    }

    /**
     * Set <p>实例数据库引擎的内存大小，单位：GB。必填，须为大于 0 的整数；与 Cpu 的组合必须是 DescribeSpecs（Engine=Nexa）返回的售卖档位之一，否则返回 InvalidParameterValue.Spec。</p>
     * @param Memory <p>实例数据库引擎的内存大小，单位：GB。必填，须为大于 0 的整数；与 Cpu 的组合必须是 DescribeSpecs（Engine=Nexa）返回的售卖档位之一，否则返回 InvalidParameterValue.Spec。</p>
     */
    public void setMemory(Long Memory) {
        this.Memory = Memory;
    }

    /**
     * Get <p>实例数据库引擎的磁盘容量，单位：GB。必填，须为大于 0 的整数，并落在该档位的磁盘上下限（DescribeSpecs 返回的 DiskMin～DiskMax）之间。</p> 
     * @return DiskSize <p>实例数据库引擎的磁盘容量，单位：GB。必填，须为大于 0 的整数，并落在该档位的磁盘上下限（DescribeSpecs 返回的 DiskMin～DiskMax）之间。</p>
     */
    public Long getDiskSize() {
        return this.DiskSize;
    }

    /**
     * Set <p>实例数据库引擎的磁盘容量，单位：GB。必填，须为大于 0 的整数，并落在该档位的磁盘上下限（DescribeSpecs 返回的 DiskMin～DiskMax）之间。</p>
     * @param DiskSize <p>实例数据库引擎的磁盘容量，单位：GB。必填，须为大于 0 的整数，并落在该档位的磁盘上下限（DescribeSpecs 返回的 DiskMin～DiskMax）之间。</p>
     */
    public void setDiskSize(Long DiskSize) {
        this.DiskSize = DiskSize;
    }

    /**
     * Get <p>实例数据库引擎的磁盘类型。必填，取值：CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘、LOCAL_SSD-本地SSD盘，传入其他值返回 InvalidParameterValue。注意：DescribeSaleInfo 返回的 DiskTypes 可能包含 CLOUD_PREMIUM，本接口当前不接受该盘型</p> 
     * @return DiskType <p>实例数据库引擎的磁盘类型。必填，取值：CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘、LOCAL_SSD-本地SSD盘，传入其他值返回 InvalidParameterValue。注意：DescribeSaleInfo 返回的 DiskTypes 可能包含 CLOUD_PREMIUM，本接口当前不接受该盘型</p>
     */
    public String getDiskType() {
        return this.DiskType;
    }

    /**
     * Set <p>实例数据库引擎的磁盘类型。必填，取值：CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘、LOCAL_SSD-本地SSD盘，传入其他值返回 InvalidParameterValue。注意：DescribeSaleInfo 返回的 DiskTypes 可能包含 CLOUD_PREMIUM，本接口当前不接受该盘型</p>
     * @param DiskType <p>实例数据库引擎的磁盘类型。必填，取值：CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘、LOCAL_SSD-本地SSD盘，传入其他值返回 InvalidParameterValue。注意：DescribeSaleInfo 返回的 DiskTypes 可能包含 CLOUD_PREMIUM，本接口当前不接受该盘型</p>
     */
    public void setDiskType(String DiskType) {
        this.DiskType = DiskType;
    }

    /**
     * Get <p>实例名称，长度 0-64 个字符。不传或传空字符串时，默认取本次生成的实例ID（tdsqlnexa- 开头）。</p> 
     * @return InstanceName <p>实例名称，长度 0-64 个字符。不传或传空字符串时，默认取本次生成的实例ID（tdsqlnexa- 开头）。</p>
     */
    public String getInstanceName() {
        return this.InstanceName;
    }

    /**
     * Set <p>实例名称，长度 0-64 个字符。不传或传空字符串时，默认取本次生成的实例ID（tdsqlnexa- 开头）。</p>
     * @param InstanceName <p>实例名称，长度 0-64 个字符。不传或传空字符串时，默认取本次生成的实例ID（tdsqlnexa- 开头）。</p>
     */
    public void setInstanceName(String InstanceName) {
        this.InstanceName = InstanceName;
    }

    /**
     * Get <p>主可用区，如 ap-guangzhou-7。与 Zones 至少传一个，两者同时传入时以 Zones 为准；须为 Region 下已开放售卖的可用区（见 DescribeSaleInfo），否则返回 InvalidParameterValue.Zone。</p> 
     * @return Zone <p>主可用区，如 ap-guangzhou-7。与 Zones 至少传一个，两者同时传入时以 Zones 为准；须为 Region 下已开放售卖的可用区（见 DescribeSaleInfo），否则返回 InvalidParameterValue.Zone。</p>
     */
    public String getZone() {
        return this.Zone;
    }

    /**
     * Set <p>主可用区，如 ap-guangzhou-7。与 Zones 至少传一个，两者同时传入时以 Zones 为准；须为 Region 下已开放售卖的可用区（见 DescribeSaleInfo），否则返回 InvalidParameterValue.Zone。</p>
     * @param Zone <p>主可用区，如 ap-guangzhou-7。与 Zones 至少传一个，两者同时传入时以 Zones 为准；须为 Region 下已开放售卖的可用区（见 DescribeSaleInfo），否则返回 InvalidParameterValue.Zone。</p>
     */
    public void setZone(String Zone) {
        this.Zone = Zone;
    }

    /**
     * Get <p>可用区列表，1-3 个元素，元素不可重复，须与 Region 同地域。首元素为主可用区，各组件的多副本按顺序轮询均分到这些可用区。与 Zone 至少传一个，同时传入时以本字段为准；超过 3 个或含重复值返回 InvalidParameterValue.Zone。高可用版（DeployMode=HighAvailability）建议传入多个可用区以获得跨可用区容灾。</p> 
     * @return Zones <p>可用区列表，1-3 个元素，元素不可重复，须与 Region 同地域。首元素为主可用区，各组件的多副本按顺序轮询均分到这些可用区。与 Zone 至少传一个，同时传入时以本字段为准；超过 3 个或含重复值返回 InvalidParameterValue.Zone。高可用版（DeployMode=HighAvailability）建议传入多个可用区以获得跨可用区容灾。</p>
     */
    public String [] getZones() {
        return this.Zones;
    }

    /**
     * Set <p>可用区列表，1-3 个元素，元素不可重复，须与 Region 同地域。首元素为主可用区，各组件的多副本按顺序轮询均分到这些可用区。与 Zone 至少传一个，同时传入时以本字段为准；超过 3 个或含重复值返回 InvalidParameterValue.Zone。高可用版（DeployMode=HighAvailability）建议传入多个可用区以获得跨可用区容灾。</p>
     * @param Zones <p>可用区列表，1-3 个元素，元素不可重复，须与 Region 同地域。首元素为主可用区，各组件的多副本按顺序轮询均分到这些可用区。与 Zone 至少传一个，同时传入时以本字段为准；超过 3 个或含重复值返回 InvalidParameterValue.Zone。高可用版（DeployMode=HighAvailability）建议传入多个可用区以获得跨可用区容灾。</p>
     */
    public void setZones(String [] Zones) {
        this.Zones = Zones;
    }

    /**
     * Get <p>Nexa 数据面（runtime）节点数，单位：个，默认 1，最小 1。管控组件 catalog 的副本数由 DeployMode 决定（高可用版 3、单节点版 1），不取本字段。</p> 
     * @return NodeCount <p>Nexa 数据面（runtime）节点数，单位：个，默认 1，最小 1。管控组件 catalog 的副本数由 DeployMode 决定（高可用版 3、单节点版 1），不取本字段。</p>
     */
    public Long getNodeCount() {
        return this.NodeCount;
    }

    /**
     * Set <p>Nexa 数据面（runtime）节点数，单位：个，默认 1，最小 1。管控组件 catalog 的副本数由 DeployMode 决定（高可用版 3、单节点版 1），不取本字段。</p>
     * @param NodeCount <p>Nexa 数据面（runtime）节点数，单位：个，默认 1，最小 1。管控组件 catalog 的副本数由 DeployMode 决定（高可用版 3、单节点版 1），不取本字段。</p>
     */
    public void setNodeCount(Long NodeCount) {
        this.NodeCount = NodeCount;
    }

    /**
     * Get <p>实例 root 账号密码，长度 8-64 位，须同时包含大写字母、小写字母、数字和特殊字符（如 !@#&*_+-）；不能包含空白字符，也不能包含 % $ = 三个字符（连接串与格式串场景会被转义或截断）。不传时由系统随机生成并加密保存。不符合规则返回 InvalidParameterValue.AdminPassword。</p> 
     * @return AdminPassword <p>实例 root 账号密码，长度 8-64 位，须同时包含大写字母、小写字母、数字和特殊字符（如 !@#&*_+-）；不能包含空白字符，也不能包含 % $ = 三个字符（连接串与格式串场景会被转义或截断）。不传时由系统随机生成并加密保存。不符合规则返回 InvalidParameterValue.AdminPassword。</p>
     */
    public String getAdminPassword() {
        return this.AdminPassword;
    }

    /**
     * Set <p>实例 root 账号密码，长度 8-64 位，须同时包含大写字母、小写字母、数字和特殊字符（如 !@#&*_+-）；不能包含空白字符，也不能包含 % $ = 三个字符（连接串与格式串场景会被转义或截断）。不传时由系统随机生成并加密保存。不符合规则返回 InvalidParameterValue.AdminPassword。</p>
     * @param AdminPassword <p>实例 root 账号密码，长度 8-64 位，须同时包含大写字母、小写字母、数字和特殊字符（如 !@#&*_+-）；不能包含空白字符，也不能包含 % $ = 三个字符（连接串与格式串场景会被转义或截断）。不传时由系统随机生成并加密保存。不符合规则返回 InvalidParameterValue.AdminPassword。</p>
     */
    public void setAdminPassword(String AdminPassword) {
        this.AdminPassword = AdminPassword;
    }

    /**
     * Get <p>创建数量，默认 1，取值 1-100（超出范围按参数校验失败返回 InvalidParameterValue）。注意：当前实现只按第一个实例创建记录并启动创建流程，返回值中其余实例ID不会被真正创建，请固定传 1。</p> 
     * @return GoodsNum <p>创建数量，默认 1，取值 1-100（超出范围按参数校验失败返回 InvalidParameterValue）。注意：当前实现只按第一个实例创建记录并启动创建流程，返回值中其余实例ID不会被真正创建，请固定传 1。</p>
     */
    public Long getGoodsNum() {
        return this.GoodsNum;
    }

    /**
     * Set <p>创建数量，默认 1，取值 1-100（超出范围按参数校验失败返回 InvalidParameterValue）。注意：当前实现只按第一个实例创建记录并启动创建流程，返回值中其余实例ID不会被真正创建，请固定传 1。</p>
     * @param GoodsNum <p>创建数量，默认 1，取值 1-100（超出范围按参数校验失败返回 InvalidParameterValue）。注意：当前实现只按第一个实例创建记录并启动创建流程，返回值中其余实例ID不会被真正创建，请固定传 1。</p>
     */
    public void setGoodsNum(Long GoodsNum) {
        this.GoodsNum = GoodsNum;
    }

    /**
     * Get <p>服务端口，当前版本不生效：端口由创建流程固定分配（MySQL 协议业务端口为 3306），本字段不参与创建。</p> 
     * @return Port <p>服务端口，当前版本不生效：端口由创建流程固定分配（MySQL 协议业务端口为 3306），本字段不参与创建。</p>
     */
    public Long getPort() {
        return this.Port;
    }

    /**
     * Set <p>服务端口，当前版本不生效：端口由创建流程固定分配（MySQL 协议业务端口为 3306），本字段不参与创建。</p>
     * @param Port <p>服务端口，当前版本不生效：端口由创建流程固定分配（MySQL 协议业务端口为 3306），本字段不参与创建。</p>
     */
    public void setPort(Long Port) {
        this.Port = Port;
    }

    /**
     * Get <p>内核版本号，如 1.2507.1.0，可通过 DescribeVersions 查询可选版本。不传时自动选取该产品最新启用的版本；传入的版本不存在或未启用时返回 InvalidParameterValue.KernelVersion。</p> 
     * @return KernelVersion <p>内核版本号，如 1.2507.1.0，可通过 DescribeVersions 查询可选版本。不传时自动选取该产品最新启用的版本；传入的版本不存在或未启用时返回 InvalidParameterValue.KernelVersion。</p>
     */
    public String getKernelVersion() {
        return this.KernelVersion;
    }

    /**
     * Set <p>内核版本号，如 1.2507.1.0，可通过 DescribeVersions 查询可选版本。不传时自动选取该产品最新启用的版本；传入的版本不存在或未启用时返回 InvalidParameterValue.KernelVersion。</p>
     * @param KernelVersion <p>内核版本号，如 1.2507.1.0，可通过 DescribeVersions 查询可选版本。不传时自动选取该产品最新启用的版本；传入的版本不存在或未启用时返回 InvalidParameterValue.KernelVersion。</p>
     */
    public void setKernelVersion(String KernelVersion) {
        this.KernelVersion = KernelVersion;
    }

    /**
     * Get <p>可用性配置，取值：HighAvailability-高可用版（管控组件 3 副本）、SingleNode-单节点版（管控组件 1 副本）。不传默认 SingleNode，传入其他值返回 InvalidParameterValue。</p> 
     * @return DeployMode <p>可用性配置，取值：HighAvailability-高可用版（管控组件 3 副本）、SingleNode-单节点版（管控组件 1 副本）。不传默认 SingleNode，传入其他值返回 InvalidParameterValue。</p>
     */
    public String getDeployMode() {
        return this.DeployMode;
    }

    /**
     * Set <p>可用性配置，取值：HighAvailability-高可用版（管控组件 3 副本）、SingleNode-单节点版（管控组件 1 副本）。不传默认 SingleNode，传入其他值返回 InvalidParameterValue。</p>
     * @param DeployMode <p>可用性配置，取值：HighAvailability-高可用版（管控组件 3 副本）、SingleNode-单节点版（管控组件 1 副本）。不传默认 SingleNode，传入其他值返回 InvalidParameterValue。</p>
     */
    public void setDeployMode(String DeployMode) {
        this.DeployMode = DeployMode;
    }

    /**
     * Get <p>是否启用 Nexa 数据面引擎（AS 组件），不传默认 true。为 false 时不创建 Nexa 引擎及其管控组件，此时 Cpu、Memory 也不再用于匹配 Nexa 售卖规格。</p> 
     * @return EnableNexa <p>是否启用 Nexa 数据面引擎（AS 组件），不传默认 true。为 false 时不创建 Nexa 引擎及其管控组件，此时 Cpu、Memory 也不再用于匹配 Nexa 售卖规格。</p>
     */
    public Boolean getEnableNexa() {
        return this.EnableNexa;
    }

    /**
     * Set <p>是否启用 Nexa 数据面引擎（AS 组件），不传默认 true。为 false 时不创建 Nexa 引擎及其管控组件，此时 Cpu、Memory 也不再用于匹配 Nexa 售卖规格。</p>
     * @param EnableNexa <p>是否启用 Nexa 数据面引擎（AS 组件），不传默认 true。为 false 时不创建 Nexa 引擎及其管控组件，此时 Cpu、Memory 也不再用于匹配 Nexa 售卖规格。</p>
     */
    public void setEnableNexa(Boolean EnableNexa) {
        this.EnableNexa = EnableNexa;
    }

    /**
     * Get <p>搜索引擎规格，不传则不启用。传入后按 SearchSpec 创建 searchmaster、search 组件，可选 SearchDashboard；Cpu 与 Memory 须命中 DescribeSpecs（Engine=Search）返回的档位。</p> 
     * @return Search <p>搜索引擎规格，不传则不启用。传入后按 SearchSpec 创建 searchmaster、search 组件，可选 SearchDashboard；Cpu 与 Memory 须命中 DescribeSpecs（Engine=Search）返回的档位。</p>
     */
    public SearchSpec getSearch() {
        return this.Search;
    }

    /**
     * Set <p>搜索引擎规格，不传则不启用。传入后按 SearchSpec 创建 searchmaster、search 组件，可选 SearchDashboard；Cpu 与 Memory 须命中 DescribeSpecs（Engine=Search）返回的档位。</p>
     * @param Search <p>搜索引擎规格，不传则不启用。传入后按 SearchSpec 创建 searchmaster、search 组件，可选 SearchDashboard；Cpu 与 Memory 须命中 DescribeSpecs（Engine=Search）返回的档位。</p>
     */
    public void setSearch(SearchSpec Search) {
        this.Search = Search;
    }

    /**
     * Get <p>分析引擎规格，不传则不启用。传入后创建 analysiscatalog 与 sqle 组件；TDE 透明数据加密开关在本结构的 EnableEncryption 中。</p> 
     * @return Analysis <p>分析引擎规格，不传则不启用。传入后创建 analysiscatalog 与 sqle 组件；TDE 透明数据加密开关在本结构的 EnableEncryption 中。</p>
     */
    public AnalysisSpec getAnalysis() {
        return this.Analysis;
    }

    /**
     * Set <p>分析引擎规格，不传则不启用。传入后创建 analysiscatalog 与 sqle 组件；TDE 透明数据加密开关在本结构的 EnableEncryption 中。</p>
     * @param Analysis <p>分析引擎规格，不传则不启用。传入后创建 analysiscatalog 与 sqle 组件；TDE 透明数据加密开关在本结构的 EnableEncryption 中。</p>
     */
    public void setAnalysis(AnalysisSpec Analysis) {
        this.Analysis = Analysis;
    }

    /**
     * Get <p>宽表引擎规格，不传则不启用。启用时由 Nexa 代持创建外部 TDSQL-B 集群（用户不感知该集群），规格与盘型按上游档位目录校验，NodeCount 须与 DeployMode 匹配，不合法返回 InvalidParameterValue.Spec。</p> 
     * @return WideTable <p>宽表引擎规格，不传则不启用。启用时由 Nexa 代持创建外部 TDSQL-B 集群（用户不感知该集群），规格与盘型按上游档位目录校验，NodeCount 须与 DeployMode 匹配，不合法返回 InvalidParameterValue.Spec。</p>
     */
    public WideTableSpec getWideTable() {
        return this.WideTable;
    }

    /**
     * Set <p>宽表引擎规格，不传则不启用。启用时由 Nexa 代持创建外部 TDSQL-B 集群（用户不感知该集群），规格与盘型按上游档位目录校验，NodeCount 须与 DeployMode 匹配，不合法返回 InvalidParameterValue.Spec。</p>
     * @param WideTable <p>宽表引擎规格，不传则不启用。启用时由 Nexa 代持创建外部 TDSQL-B 集群（用户不感知该集群），规格与盘型按上游档位目录校验，NodeCount 须与 DeployMode 匹配，不合法返回 InvalidParameterValue.Spec。</p>
     */
    public void setWideTable(WideTableSpec WideTable) {
        this.WideTable = WideTable;
    }

    /**
     * Get <p>NTS 传输服务规格，不传则不启用。ntsmaster 固定 2 节点，NodeCount 作为 nts 组件的节点数，Cpu 与 Memory 由两个组件共用。</p> 
     * @return NTS <p>NTS 传输服务规格，不传则不启用。ntsmaster 固定 2 节点，NodeCount 作为 nts 组件的节点数，Cpu 与 Memory 由两个组件共用。</p>
     */
    public NTSSpec getNTS() {
        return this.NTS;
    }

    /**
     * Set <p>NTS 传输服务规格，不传则不启用。ntsmaster 固定 2 节点，NodeCount 作为 nts 组件的节点数，Cpu 与 Memory 由两个组件共用。</p>
     * @param NTS <p>NTS 传输服务规格，不传则不启用。ntsmaster 固定 2 节点，NodeCount 作为 nts 组件的节点数，Cpu 与 Memory 由两个组件共用。</p>
     */
    public void setNTS(NTSSpec NTS) {
        this.NTS = NTS;
    }

    /**
     * Get <p>是否启用 GooseFS 缓存加速，默认 false。创建时据此从 COS 资源池分配桶：启用时只匹配已配置 GooseFS 的桶，未启用时只匹配未配置 GooseFS 的桶。</p> 
     * @return EnableGooseFS <p>是否启用 GooseFS 缓存加速，默认 false。创建时据此从 COS 资源池分配桶：启用时只匹配已配置 GooseFS 的桶，未启用时只匹配未配置 GooseFS 的桶。</p>
     */
    public Boolean getEnableGooseFS() {
        return this.EnableGooseFS;
    }

    /**
     * Set <p>是否启用 GooseFS 缓存加速，默认 false。创建时据此从 COS 资源池分配桶：启用时只匹配已配置 GooseFS 的桶，未启用时只匹配未配置 GooseFS 的桶。</p>
     * @param EnableGooseFS <p>是否启用 GooseFS 缓存加速，默认 false。创建时据此从 COS 资源池分配桶：启用时只匹配已配置 GooseFS 的桶，未启用时只匹配未配置 GooseFS 的桶。</p>
     */
    public void setEnableGooseFS(Boolean EnableGooseFS) {
        this.EnableGooseFS = EnableGooseFS;
    }

    /**
     * Get <p>AI 计算引擎（MCE Ray 算力底座）购买选项，不传则不开通。开通作为创建流程的阻塞子步骤，实例需等 AI 引擎就绪后才置为 running，开通失败实例进入 blocked。</p> 
     * @return AiEngine <p>AI 计算引擎（MCE Ray 算力底座）购买选项，不传则不开通。开通作为创建流程的阻塞子步骤，实例需等 AI 引擎就绪后才置为 running，开通失败实例进入 blocked。</p>
     */
    public AiEngineSpec getAiEngine() {
        return this.AiEngine;
    }

    /**
     * Set <p>AI 计算引擎（MCE Ray 算力底座）购买选项，不传则不开通。开通作为创建流程的阻塞子步骤，实例需等 AI 引擎就绪后才置为 running，开通失败实例进入 blocked。</p>
     * @param AiEngine <p>AI 计算引擎（MCE Ray 算力底座）购买选项，不传则不开通。开通作为创建流程的阻塞子步骤，实例需等 AI 引擎就绪后才置为 running，开通失败实例进入 blocked。</p>
     */
    public void setAiEngine(AiEngineSpec AiEngine) {
        this.AiEngine = AiEngine;
    }

    public CreateInstancesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateInstancesRequest(CreateInstancesRequest source) {
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.Cpu != null) {
            this.Cpu = new Long(source.Cpu);
        }
        if (source.Memory != null) {
            this.Memory = new Long(source.Memory);
        }
        if (source.DiskSize != null) {
            this.DiskSize = new Long(source.DiskSize);
        }
        if (source.DiskType != null) {
            this.DiskType = new String(source.DiskType);
        }
        if (source.InstanceName != null) {
            this.InstanceName = new String(source.InstanceName);
        }
        if (source.Zone != null) {
            this.Zone = new String(source.Zone);
        }
        if (source.Zones != null) {
            this.Zones = new String[source.Zones.length];
            for (int i = 0; i < source.Zones.length; i++) {
                this.Zones[i] = new String(source.Zones[i]);
            }
        }
        if (source.NodeCount != null) {
            this.NodeCount = new Long(source.NodeCount);
        }
        if (source.AdminPassword != null) {
            this.AdminPassword = new String(source.AdminPassword);
        }
        if (source.GoodsNum != null) {
            this.GoodsNum = new Long(source.GoodsNum);
        }
        if (source.Port != null) {
            this.Port = new Long(source.Port);
        }
        if (source.KernelVersion != null) {
            this.KernelVersion = new String(source.KernelVersion);
        }
        if (source.DeployMode != null) {
            this.DeployMode = new String(source.DeployMode);
        }
        if (source.EnableNexa != null) {
            this.EnableNexa = new Boolean(source.EnableNexa);
        }
        if (source.Search != null) {
            this.Search = new SearchSpec(source.Search);
        }
        if (source.Analysis != null) {
            this.Analysis = new AnalysisSpec(source.Analysis);
        }
        if (source.WideTable != null) {
            this.WideTable = new WideTableSpec(source.WideTable);
        }
        if (source.NTS != null) {
            this.NTS = new NTSSpec(source.NTS);
        }
        if (source.EnableGooseFS != null) {
            this.EnableGooseFS = new Boolean(source.EnableGooseFS);
        }
        if (source.AiEngine != null) {
            this.AiEngine = new AiEngineSpec(source.AiEngine);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "Memory", this.Memory);
        this.setParamSimple(map, prefix + "DiskSize", this.DiskSize);
        this.setParamSimple(map, prefix + "DiskType", this.DiskType);
        this.setParamSimple(map, prefix + "InstanceName", this.InstanceName);
        this.setParamSimple(map, prefix + "Zone", this.Zone);
        this.setParamArraySimple(map, prefix + "Zones.", this.Zones);
        this.setParamSimple(map, prefix + "NodeCount", this.NodeCount);
        this.setParamSimple(map, prefix + "AdminPassword", this.AdminPassword);
        this.setParamSimple(map, prefix + "GoodsNum", this.GoodsNum);
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "KernelVersion", this.KernelVersion);
        this.setParamSimple(map, prefix + "DeployMode", this.DeployMode);
        this.setParamSimple(map, prefix + "EnableNexa", this.EnableNexa);
        this.setParamObj(map, prefix + "Search.", this.Search);
        this.setParamObj(map, prefix + "Analysis.", this.Analysis);
        this.setParamObj(map, prefix + "WideTable.", this.WideTable);
        this.setParamObj(map, prefix + "NTS.", this.NTS);
        this.setParamSimple(map, prefix + "EnableGooseFS", this.EnableGooseFS);
        this.setParamObj(map, prefix + "AiEngine.", this.AiEngine);

    }
}

