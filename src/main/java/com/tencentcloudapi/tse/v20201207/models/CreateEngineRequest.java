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
package com.tencentcloudapi.tse.v20201207.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateEngineRequest extends AbstractModel {

    /**
    * <p>引擎类型。参考值：</p><ul><li>zookeeper</li><li>nacos</li><li>consul</li><li>apollo</li><li>eureka</li><li>polaris</li></ul>
    */
    @SerializedName("EngineType")
    @Expose
    private String EngineType;

    /**
    * <p>引擎的开源版本。每种引擎支持的开源版本不同，请参考产品文档或者控制台购买页</p>
    */
    @SerializedName("EngineVersion")
    @Expose
    private String EngineVersion;

    /**
    * <p>引擎的产品版本。参考值：</p><ul><li>STANDARD： 标准版</li><li>PROFESSIONAL: 专业版（Zookeeper）/企业版（PolarisMesh）</li></ul><p>引擎各版本及可选择的规格、节点数说明：<br>apollo - STANDARD版本<br>规格列表：1C2G、2C4G、4C8G、8C16G、16C32G<br>节点数：1，2，3，4，5</p><p>eureka - STANDARD版本<br>规格列表：1C2G、2C4G、4C8G、8C16G、16C32G<br>节点数：3，4，5</p><p>polarismesh - STANDARD版本<br>规格列表：NUM50、NUM100、NUM200、NUM500、NUM1000、NUM5000、NUM10000、NUM50000</p><p>兼容原spec-xxxxxx形式的规格ID</p>
    */
    @SerializedName("EngineProductVersion")
    @Expose
    private String EngineProductVersion;

    /**
    * <p>引擎所在地域。参考值说明：<br>中国区 参考值：</p><ul><li>ap-guangzhou：广州</li><li>ap-beijing：北京</li><li>ap-chengdu：成都</li><li>ap-chongqing：重庆</li><li>ap-nanjing：南京</li><li>ap-shanghai：上海</li><li>ap-hongkong：香港</li><li>ap-taipei：台北<br>亚太区 参考值：</li><li>ap-jakarta：雅加达</li><li>ap-singapore：新加坡<br>北美区 参考值</li><li>na-siliconvalley：硅谷</li><li>na-ashburn: 弗吉尼亚<br>金融专区 参考值</li><li>ap-beijing-fsi：北京金融</li><li>ap-shanghai-fsi：上海金融</li><li>ap-shenzhen-fsi：深圳金融</li></ul>
    */
    @SerializedName("EngineRegion")
    @Expose
    private String EngineRegion;

    /**
    * <p>引擎名称。参考值：</p><ul><li>eurek-test</li></ul>
    */
    @SerializedName("EngineName")
    @Expose
    private String EngineName;

    /**
    * <p>付费类型。参考值：</p><ul><li>0：后付费</li><li>1：预付费（接口暂不支持创建预付费实例）</li></ul>
    */
    @SerializedName("TradeType")
    @Expose
    private Long TradeType;

    /**
    * <p>引擎的节点规格 ID。参见EngineProductVersion字段说明<br>北极星支持的引擎规格ID与节点数对应关系：<br>基础版：<br>spec-c160bas1 500<br>spec-c160bas2 1000<br>spec-c160bas3 2000<br>spec-c160bas4 5000<br>spec-c160bas5 10000<br>spec-c160bas6 20000<br>spec-c160bas7 50000<br>企业版：<br>spec-c160pro50 50<br>spec-c160pro100 100<br>spec-c160pro200 200<br>spec-c160pro500 500<br>spec-c160pro1k 1000<br>spec-c160pro5k 5000<br>spec-c160pro10k 10000<br>spec-c160pro20k 20000<br>spec-c160pro50k 50000<br>开发版：<br>spec-c160dev1 50</p>
    */
    @SerializedName("EngineResourceSpec")
    @Expose
    private String EngineResourceSpec;

    /**
    * <p>引擎的节点数量。参见EngineProductVersion字段说明</p>
    */
    @SerializedName("EngineNodeNum")
    @Expose
    private Long EngineNodeNum;

    /**
    * <p>VPC ID。在 VPC 的子网内分配一个 IP 作为引擎的访问地址。参考值：</p><ul><li>vpc-conz6aix</li></ul>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>子网 ID。在 VPC 的子网内分配一个 IP 作为引擎的访问地址。参考值：</p><ul><li>subnet-ahde9me9</li></ul>
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>Apollo 环境配置参数列表。参数说明：<br>如果创建Apollo类型，此参数为必填的环境信息列表，最多可选4个环境。环境信息参数说明：</p><ul><li>Name：环境名。参考值：prod, dev, fat, uat</li><li>EngineResourceSpec：环境内引擎的节点规格ID。参见EngineProductVersion参数说明</li><li>EngineNodeNum：环境内引擎的节点数量。参见EngineProductVersion参数说明，其中prod环境支持的节点数为2，3，4，5</li><li>StorageCapacity：配置存储空间大小，以GB为单位，步长为5.参考值：35</li><li>VpcId：VPC ID。参考值：vpc-conz6aix</li><li>SubnetId：子网 ID。参考值：subnet-ahde9me9</li></ul>
    */
    @SerializedName("ApolloEnvParams")
    @Expose
    private ApolloEnvParam [] ApolloEnvParams;

    /**
    * <p>引擎的标签列表。用户自定义的key/value形式，无参考值</p>
    */
    @SerializedName("EngineTags")
    @Expose
    private InstanceTagInfo [] EngineTags;

    /**
    * <p>引擎的初始账号信息。可设置参数：</p><ul><li>Name：控制台初始用户名</li><li>Password：控制台初始密码</li><li>Token：引擎接口的管理员 Token</li></ul>
    */
    @SerializedName("EngineAdmin")
    @Expose
    private EngineAdmin EngineAdmin;

    /**
    * <p>预付费时长，以月为单位</p>
    */
    @SerializedName("PrepaidPeriod")
    @Expose
    private Long PrepaidPeriod;

    /**
    * <p>自动续费标记，仅预付费使用。参考值：</p><ul><li>0：不自动续费</li><li>1：自动续费</li></ul>
    */
    @SerializedName("PrepaidRenewFlag")
    @Expose
    private Long PrepaidRenewFlag;

    /**
    * <p>跨地域部署的引擎地域配置详情<br>zk标准版没有跨地域部署，请不要填写<br>zk专业版跨地域部署开启了固定Leader所在地域，需要满足以下条件</p><ul><li>固定Leader所在地域当前仅支持跨两个地域</li><li>leader地域的副本数必须是3/2 + 1，5/2+1，7/2+1，也就是 2，3，4</li></ul>
    */
    @SerializedName("EngineRegionInfos")
    @Expose
    private EngineRegionInfo [] EngineRegionInfos;

    /**
    * <p>zk标准版请填CLOUD_PREMIUM，zk标准版无法选择磁盘类型和磁盘容量，默认为CLOUD_PREMIUM<br>zk专业版可以为：CLOUD_SSD,CLOUD_SSD_PLUS,CLOUD_PREMIUM</p>
    */
    @SerializedName("StorageType")
    @Expose
    private String StorageType;

    /**
    * <p>zk标准版请填50，zk标准版无法选择磁盘类型和磁盘容量，磁盘容量默认为50</p>
    */
    @SerializedName("StorageCapacity")
    @Expose
    private Long StorageCapacity;

    /**
    * <p>zk专业版至多有两个盘，且磁盘的容量在50-3200之间<br>如果只有一个磁盘，storageCapacity与storageOption里面的capacity应该一致</p>
    */
    @SerializedName("StorageOption")
    @Expose
    private StorageOption [] StorageOption;

    /**
    * <p>ZK引擎实例，可用区分布约束，STRICT:强约束，PERMISSIVE: 弱约束</p>
    */
    @SerializedName("AffinityConstraint")
    @Expose
    private String AffinityConstraint;

    /**
    * <p>指定zone id列表</p>
    */
    @SerializedName("ZoneIds")
    @Expose
    private Long [] ZoneIds;

    /**
    * <p>地域特殊标签，用于区分相同地域，不通的业务属性</p>
    */
    @SerializedName("EngineRegionTag")
    @Expose
    private String EngineRegionTag;

    /**
    * <p>Zookeeper 环境配置参数列表</p>
    */
    @SerializedName("ZooKeeperConfigInfoList")
    @Expose
    private ZooKeeperConfigInfo [] ZooKeeperConfigInfoList;

    /**
     * Get <p>引擎类型。参考值：</p><ul><li>zookeeper</li><li>nacos</li><li>consul</li><li>apollo</li><li>eureka</li><li>polaris</li></ul> 
     * @return EngineType <p>引擎类型。参考值：</p><ul><li>zookeeper</li><li>nacos</li><li>consul</li><li>apollo</li><li>eureka</li><li>polaris</li></ul>
     */
    public String getEngineType() {
        return this.EngineType;
    }

    /**
     * Set <p>引擎类型。参考值：</p><ul><li>zookeeper</li><li>nacos</li><li>consul</li><li>apollo</li><li>eureka</li><li>polaris</li></ul>
     * @param EngineType <p>引擎类型。参考值：</p><ul><li>zookeeper</li><li>nacos</li><li>consul</li><li>apollo</li><li>eureka</li><li>polaris</li></ul>
     */
    public void setEngineType(String EngineType) {
        this.EngineType = EngineType;
    }

    /**
     * Get <p>引擎的开源版本。每种引擎支持的开源版本不同，请参考产品文档或者控制台购买页</p> 
     * @return EngineVersion <p>引擎的开源版本。每种引擎支持的开源版本不同，请参考产品文档或者控制台购买页</p>
     */
    public String getEngineVersion() {
        return this.EngineVersion;
    }

    /**
     * Set <p>引擎的开源版本。每种引擎支持的开源版本不同，请参考产品文档或者控制台购买页</p>
     * @param EngineVersion <p>引擎的开源版本。每种引擎支持的开源版本不同，请参考产品文档或者控制台购买页</p>
     */
    public void setEngineVersion(String EngineVersion) {
        this.EngineVersion = EngineVersion;
    }

    /**
     * Get <p>引擎的产品版本。参考值：</p><ul><li>STANDARD： 标准版</li><li>PROFESSIONAL: 专业版（Zookeeper）/企业版（PolarisMesh）</li></ul><p>引擎各版本及可选择的规格、节点数说明：<br>apollo - STANDARD版本<br>规格列表：1C2G、2C4G、4C8G、8C16G、16C32G<br>节点数：1，2，3，4，5</p><p>eureka - STANDARD版本<br>规格列表：1C2G、2C4G、4C8G、8C16G、16C32G<br>节点数：3，4，5</p><p>polarismesh - STANDARD版本<br>规格列表：NUM50、NUM100、NUM200、NUM500、NUM1000、NUM5000、NUM10000、NUM50000</p><p>兼容原spec-xxxxxx形式的规格ID</p> 
     * @return EngineProductVersion <p>引擎的产品版本。参考值：</p><ul><li>STANDARD： 标准版</li><li>PROFESSIONAL: 专业版（Zookeeper）/企业版（PolarisMesh）</li></ul><p>引擎各版本及可选择的规格、节点数说明：<br>apollo - STANDARD版本<br>规格列表：1C2G、2C4G、4C8G、8C16G、16C32G<br>节点数：1，2，3，4，5</p><p>eureka - STANDARD版本<br>规格列表：1C2G、2C4G、4C8G、8C16G、16C32G<br>节点数：3，4，5</p><p>polarismesh - STANDARD版本<br>规格列表：NUM50、NUM100、NUM200、NUM500、NUM1000、NUM5000、NUM10000、NUM50000</p><p>兼容原spec-xxxxxx形式的规格ID</p>
     */
    public String getEngineProductVersion() {
        return this.EngineProductVersion;
    }

    /**
     * Set <p>引擎的产品版本。参考值：</p><ul><li>STANDARD： 标准版</li><li>PROFESSIONAL: 专业版（Zookeeper）/企业版（PolarisMesh）</li></ul><p>引擎各版本及可选择的规格、节点数说明：<br>apollo - STANDARD版本<br>规格列表：1C2G、2C4G、4C8G、8C16G、16C32G<br>节点数：1，2，3，4，5</p><p>eureka - STANDARD版本<br>规格列表：1C2G、2C4G、4C8G、8C16G、16C32G<br>节点数：3，4，5</p><p>polarismesh - STANDARD版本<br>规格列表：NUM50、NUM100、NUM200、NUM500、NUM1000、NUM5000、NUM10000、NUM50000</p><p>兼容原spec-xxxxxx形式的规格ID</p>
     * @param EngineProductVersion <p>引擎的产品版本。参考值：</p><ul><li>STANDARD： 标准版</li><li>PROFESSIONAL: 专业版（Zookeeper）/企业版（PolarisMesh）</li></ul><p>引擎各版本及可选择的规格、节点数说明：<br>apollo - STANDARD版本<br>规格列表：1C2G、2C4G、4C8G、8C16G、16C32G<br>节点数：1，2，3，4，5</p><p>eureka - STANDARD版本<br>规格列表：1C2G、2C4G、4C8G、8C16G、16C32G<br>节点数：3，4，5</p><p>polarismesh - STANDARD版本<br>规格列表：NUM50、NUM100、NUM200、NUM500、NUM1000、NUM5000、NUM10000、NUM50000</p><p>兼容原spec-xxxxxx形式的规格ID</p>
     */
    public void setEngineProductVersion(String EngineProductVersion) {
        this.EngineProductVersion = EngineProductVersion;
    }

    /**
     * Get <p>引擎所在地域。参考值说明：<br>中国区 参考值：</p><ul><li>ap-guangzhou：广州</li><li>ap-beijing：北京</li><li>ap-chengdu：成都</li><li>ap-chongqing：重庆</li><li>ap-nanjing：南京</li><li>ap-shanghai：上海</li><li>ap-hongkong：香港</li><li>ap-taipei：台北<br>亚太区 参考值：</li><li>ap-jakarta：雅加达</li><li>ap-singapore：新加坡<br>北美区 参考值</li><li>na-siliconvalley：硅谷</li><li>na-ashburn: 弗吉尼亚<br>金融专区 参考值</li><li>ap-beijing-fsi：北京金融</li><li>ap-shanghai-fsi：上海金融</li><li>ap-shenzhen-fsi：深圳金融</li></ul> 
     * @return EngineRegion <p>引擎所在地域。参考值说明：<br>中国区 参考值：</p><ul><li>ap-guangzhou：广州</li><li>ap-beijing：北京</li><li>ap-chengdu：成都</li><li>ap-chongqing：重庆</li><li>ap-nanjing：南京</li><li>ap-shanghai：上海</li><li>ap-hongkong：香港</li><li>ap-taipei：台北<br>亚太区 参考值：</li><li>ap-jakarta：雅加达</li><li>ap-singapore：新加坡<br>北美区 参考值</li><li>na-siliconvalley：硅谷</li><li>na-ashburn: 弗吉尼亚<br>金融专区 参考值</li><li>ap-beijing-fsi：北京金融</li><li>ap-shanghai-fsi：上海金融</li><li>ap-shenzhen-fsi：深圳金融</li></ul>
     */
    public String getEngineRegion() {
        return this.EngineRegion;
    }

    /**
     * Set <p>引擎所在地域。参考值说明：<br>中国区 参考值：</p><ul><li>ap-guangzhou：广州</li><li>ap-beijing：北京</li><li>ap-chengdu：成都</li><li>ap-chongqing：重庆</li><li>ap-nanjing：南京</li><li>ap-shanghai：上海</li><li>ap-hongkong：香港</li><li>ap-taipei：台北<br>亚太区 参考值：</li><li>ap-jakarta：雅加达</li><li>ap-singapore：新加坡<br>北美区 参考值</li><li>na-siliconvalley：硅谷</li><li>na-ashburn: 弗吉尼亚<br>金融专区 参考值</li><li>ap-beijing-fsi：北京金融</li><li>ap-shanghai-fsi：上海金融</li><li>ap-shenzhen-fsi：深圳金融</li></ul>
     * @param EngineRegion <p>引擎所在地域。参考值说明：<br>中国区 参考值：</p><ul><li>ap-guangzhou：广州</li><li>ap-beijing：北京</li><li>ap-chengdu：成都</li><li>ap-chongqing：重庆</li><li>ap-nanjing：南京</li><li>ap-shanghai：上海</li><li>ap-hongkong：香港</li><li>ap-taipei：台北<br>亚太区 参考值：</li><li>ap-jakarta：雅加达</li><li>ap-singapore：新加坡<br>北美区 参考值</li><li>na-siliconvalley：硅谷</li><li>na-ashburn: 弗吉尼亚<br>金融专区 参考值</li><li>ap-beijing-fsi：北京金融</li><li>ap-shanghai-fsi：上海金融</li><li>ap-shenzhen-fsi：深圳金融</li></ul>
     */
    public void setEngineRegion(String EngineRegion) {
        this.EngineRegion = EngineRegion;
    }

    /**
     * Get <p>引擎名称。参考值：</p><ul><li>eurek-test</li></ul> 
     * @return EngineName <p>引擎名称。参考值：</p><ul><li>eurek-test</li></ul>
     */
    public String getEngineName() {
        return this.EngineName;
    }

    /**
     * Set <p>引擎名称。参考值：</p><ul><li>eurek-test</li></ul>
     * @param EngineName <p>引擎名称。参考值：</p><ul><li>eurek-test</li></ul>
     */
    public void setEngineName(String EngineName) {
        this.EngineName = EngineName;
    }

    /**
     * Get <p>付费类型。参考值：</p><ul><li>0：后付费</li><li>1：预付费（接口暂不支持创建预付费实例）</li></ul> 
     * @return TradeType <p>付费类型。参考值：</p><ul><li>0：后付费</li><li>1：预付费（接口暂不支持创建预付费实例）</li></ul>
     */
    public Long getTradeType() {
        return this.TradeType;
    }

    /**
     * Set <p>付费类型。参考值：</p><ul><li>0：后付费</li><li>1：预付费（接口暂不支持创建预付费实例）</li></ul>
     * @param TradeType <p>付费类型。参考值：</p><ul><li>0：后付费</li><li>1：预付费（接口暂不支持创建预付费实例）</li></ul>
     */
    public void setTradeType(Long TradeType) {
        this.TradeType = TradeType;
    }

    /**
     * Get <p>引擎的节点规格 ID。参见EngineProductVersion字段说明<br>北极星支持的引擎规格ID与节点数对应关系：<br>基础版：<br>spec-c160bas1 500<br>spec-c160bas2 1000<br>spec-c160bas3 2000<br>spec-c160bas4 5000<br>spec-c160bas5 10000<br>spec-c160bas6 20000<br>spec-c160bas7 50000<br>企业版：<br>spec-c160pro50 50<br>spec-c160pro100 100<br>spec-c160pro200 200<br>spec-c160pro500 500<br>spec-c160pro1k 1000<br>spec-c160pro5k 5000<br>spec-c160pro10k 10000<br>spec-c160pro20k 20000<br>spec-c160pro50k 50000<br>开发版：<br>spec-c160dev1 50</p> 
     * @return EngineResourceSpec <p>引擎的节点规格 ID。参见EngineProductVersion字段说明<br>北极星支持的引擎规格ID与节点数对应关系：<br>基础版：<br>spec-c160bas1 500<br>spec-c160bas2 1000<br>spec-c160bas3 2000<br>spec-c160bas4 5000<br>spec-c160bas5 10000<br>spec-c160bas6 20000<br>spec-c160bas7 50000<br>企业版：<br>spec-c160pro50 50<br>spec-c160pro100 100<br>spec-c160pro200 200<br>spec-c160pro500 500<br>spec-c160pro1k 1000<br>spec-c160pro5k 5000<br>spec-c160pro10k 10000<br>spec-c160pro20k 20000<br>spec-c160pro50k 50000<br>开发版：<br>spec-c160dev1 50</p>
     */
    public String getEngineResourceSpec() {
        return this.EngineResourceSpec;
    }

    /**
     * Set <p>引擎的节点规格 ID。参见EngineProductVersion字段说明<br>北极星支持的引擎规格ID与节点数对应关系：<br>基础版：<br>spec-c160bas1 500<br>spec-c160bas2 1000<br>spec-c160bas3 2000<br>spec-c160bas4 5000<br>spec-c160bas5 10000<br>spec-c160bas6 20000<br>spec-c160bas7 50000<br>企业版：<br>spec-c160pro50 50<br>spec-c160pro100 100<br>spec-c160pro200 200<br>spec-c160pro500 500<br>spec-c160pro1k 1000<br>spec-c160pro5k 5000<br>spec-c160pro10k 10000<br>spec-c160pro20k 20000<br>spec-c160pro50k 50000<br>开发版：<br>spec-c160dev1 50</p>
     * @param EngineResourceSpec <p>引擎的节点规格 ID。参见EngineProductVersion字段说明<br>北极星支持的引擎规格ID与节点数对应关系：<br>基础版：<br>spec-c160bas1 500<br>spec-c160bas2 1000<br>spec-c160bas3 2000<br>spec-c160bas4 5000<br>spec-c160bas5 10000<br>spec-c160bas6 20000<br>spec-c160bas7 50000<br>企业版：<br>spec-c160pro50 50<br>spec-c160pro100 100<br>spec-c160pro200 200<br>spec-c160pro500 500<br>spec-c160pro1k 1000<br>spec-c160pro5k 5000<br>spec-c160pro10k 10000<br>spec-c160pro20k 20000<br>spec-c160pro50k 50000<br>开发版：<br>spec-c160dev1 50</p>
     */
    public void setEngineResourceSpec(String EngineResourceSpec) {
        this.EngineResourceSpec = EngineResourceSpec;
    }

    /**
     * Get <p>引擎的节点数量。参见EngineProductVersion字段说明</p> 
     * @return EngineNodeNum <p>引擎的节点数量。参见EngineProductVersion字段说明</p>
     */
    public Long getEngineNodeNum() {
        return this.EngineNodeNum;
    }

    /**
     * Set <p>引擎的节点数量。参见EngineProductVersion字段说明</p>
     * @param EngineNodeNum <p>引擎的节点数量。参见EngineProductVersion字段说明</p>
     */
    public void setEngineNodeNum(Long EngineNodeNum) {
        this.EngineNodeNum = EngineNodeNum;
    }

    /**
     * Get <p>VPC ID。在 VPC 的子网内分配一个 IP 作为引擎的访问地址。参考值：</p><ul><li>vpc-conz6aix</li></ul> 
     * @return VpcId <p>VPC ID。在 VPC 的子网内分配一个 IP 作为引擎的访问地址。参考值：</p><ul><li>vpc-conz6aix</li></ul>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>VPC ID。在 VPC 的子网内分配一个 IP 作为引擎的访问地址。参考值：</p><ul><li>vpc-conz6aix</li></ul>
     * @param VpcId <p>VPC ID。在 VPC 的子网内分配一个 IP 作为引擎的访问地址。参考值：</p><ul><li>vpc-conz6aix</li></ul>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>子网 ID。在 VPC 的子网内分配一个 IP 作为引擎的访问地址。参考值：</p><ul><li>subnet-ahde9me9</li></ul> 
     * @return SubnetId <p>子网 ID。在 VPC 的子网内分配一个 IP 作为引擎的访问地址。参考值：</p><ul><li>subnet-ahde9me9</li></ul>
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>子网 ID。在 VPC 的子网内分配一个 IP 作为引擎的访问地址。参考值：</p><ul><li>subnet-ahde9me9</li></ul>
     * @param SubnetId <p>子网 ID。在 VPC 的子网内分配一个 IP 作为引擎的访问地址。参考值：</p><ul><li>subnet-ahde9me9</li></ul>
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>Apollo 环境配置参数列表。参数说明：<br>如果创建Apollo类型，此参数为必填的环境信息列表，最多可选4个环境。环境信息参数说明：</p><ul><li>Name：环境名。参考值：prod, dev, fat, uat</li><li>EngineResourceSpec：环境内引擎的节点规格ID。参见EngineProductVersion参数说明</li><li>EngineNodeNum：环境内引擎的节点数量。参见EngineProductVersion参数说明，其中prod环境支持的节点数为2，3，4，5</li><li>StorageCapacity：配置存储空间大小，以GB为单位，步长为5.参考值：35</li><li>VpcId：VPC ID。参考值：vpc-conz6aix</li><li>SubnetId：子网 ID。参考值：subnet-ahde9me9</li></ul> 
     * @return ApolloEnvParams <p>Apollo 环境配置参数列表。参数说明：<br>如果创建Apollo类型，此参数为必填的环境信息列表，最多可选4个环境。环境信息参数说明：</p><ul><li>Name：环境名。参考值：prod, dev, fat, uat</li><li>EngineResourceSpec：环境内引擎的节点规格ID。参见EngineProductVersion参数说明</li><li>EngineNodeNum：环境内引擎的节点数量。参见EngineProductVersion参数说明，其中prod环境支持的节点数为2，3，4，5</li><li>StorageCapacity：配置存储空间大小，以GB为单位，步长为5.参考值：35</li><li>VpcId：VPC ID。参考值：vpc-conz6aix</li><li>SubnetId：子网 ID。参考值：subnet-ahde9me9</li></ul>
     */
    public ApolloEnvParam [] getApolloEnvParams() {
        return this.ApolloEnvParams;
    }

    /**
     * Set <p>Apollo 环境配置参数列表。参数说明：<br>如果创建Apollo类型，此参数为必填的环境信息列表，最多可选4个环境。环境信息参数说明：</p><ul><li>Name：环境名。参考值：prod, dev, fat, uat</li><li>EngineResourceSpec：环境内引擎的节点规格ID。参见EngineProductVersion参数说明</li><li>EngineNodeNum：环境内引擎的节点数量。参见EngineProductVersion参数说明，其中prod环境支持的节点数为2，3，4，5</li><li>StorageCapacity：配置存储空间大小，以GB为单位，步长为5.参考值：35</li><li>VpcId：VPC ID。参考值：vpc-conz6aix</li><li>SubnetId：子网 ID。参考值：subnet-ahde9me9</li></ul>
     * @param ApolloEnvParams <p>Apollo 环境配置参数列表。参数说明：<br>如果创建Apollo类型，此参数为必填的环境信息列表，最多可选4个环境。环境信息参数说明：</p><ul><li>Name：环境名。参考值：prod, dev, fat, uat</li><li>EngineResourceSpec：环境内引擎的节点规格ID。参见EngineProductVersion参数说明</li><li>EngineNodeNum：环境内引擎的节点数量。参见EngineProductVersion参数说明，其中prod环境支持的节点数为2，3，4，5</li><li>StorageCapacity：配置存储空间大小，以GB为单位，步长为5.参考值：35</li><li>VpcId：VPC ID。参考值：vpc-conz6aix</li><li>SubnetId：子网 ID。参考值：subnet-ahde9me9</li></ul>
     */
    public void setApolloEnvParams(ApolloEnvParam [] ApolloEnvParams) {
        this.ApolloEnvParams = ApolloEnvParams;
    }

    /**
     * Get <p>引擎的标签列表。用户自定义的key/value形式，无参考值</p> 
     * @return EngineTags <p>引擎的标签列表。用户自定义的key/value形式，无参考值</p>
     */
    public InstanceTagInfo [] getEngineTags() {
        return this.EngineTags;
    }

    /**
     * Set <p>引擎的标签列表。用户自定义的key/value形式，无参考值</p>
     * @param EngineTags <p>引擎的标签列表。用户自定义的key/value形式，无参考值</p>
     */
    public void setEngineTags(InstanceTagInfo [] EngineTags) {
        this.EngineTags = EngineTags;
    }

    /**
     * Get <p>引擎的初始账号信息。可设置参数：</p><ul><li>Name：控制台初始用户名</li><li>Password：控制台初始密码</li><li>Token：引擎接口的管理员 Token</li></ul> 
     * @return EngineAdmin <p>引擎的初始账号信息。可设置参数：</p><ul><li>Name：控制台初始用户名</li><li>Password：控制台初始密码</li><li>Token：引擎接口的管理员 Token</li></ul>
     */
    public EngineAdmin getEngineAdmin() {
        return this.EngineAdmin;
    }

    /**
     * Set <p>引擎的初始账号信息。可设置参数：</p><ul><li>Name：控制台初始用户名</li><li>Password：控制台初始密码</li><li>Token：引擎接口的管理员 Token</li></ul>
     * @param EngineAdmin <p>引擎的初始账号信息。可设置参数：</p><ul><li>Name：控制台初始用户名</li><li>Password：控制台初始密码</li><li>Token：引擎接口的管理员 Token</li></ul>
     */
    public void setEngineAdmin(EngineAdmin EngineAdmin) {
        this.EngineAdmin = EngineAdmin;
    }

    /**
     * Get <p>预付费时长，以月为单位</p> 
     * @return PrepaidPeriod <p>预付费时长，以月为单位</p>
     */
    public Long getPrepaidPeriod() {
        return this.PrepaidPeriod;
    }

    /**
     * Set <p>预付费时长，以月为单位</p>
     * @param PrepaidPeriod <p>预付费时长，以月为单位</p>
     */
    public void setPrepaidPeriod(Long PrepaidPeriod) {
        this.PrepaidPeriod = PrepaidPeriod;
    }

    /**
     * Get <p>自动续费标记，仅预付费使用。参考值：</p><ul><li>0：不自动续费</li><li>1：自动续费</li></ul> 
     * @return PrepaidRenewFlag <p>自动续费标记，仅预付费使用。参考值：</p><ul><li>0：不自动续费</li><li>1：自动续费</li></ul>
     */
    public Long getPrepaidRenewFlag() {
        return this.PrepaidRenewFlag;
    }

    /**
     * Set <p>自动续费标记，仅预付费使用。参考值：</p><ul><li>0：不自动续费</li><li>1：自动续费</li></ul>
     * @param PrepaidRenewFlag <p>自动续费标记，仅预付费使用。参考值：</p><ul><li>0：不自动续费</li><li>1：自动续费</li></ul>
     */
    public void setPrepaidRenewFlag(Long PrepaidRenewFlag) {
        this.PrepaidRenewFlag = PrepaidRenewFlag;
    }

    /**
     * Get <p>跨地域部署的引擎地域配置详情<br>zk标准版没有跨地域部署，请不要填写<br>zk专业版跨地域部署开启了固定Leader所在地域，需要满足以下条件</p><ul><li>固定Leader所在地域当前仅支持跨两个地域</li><li>leader地域的副本数必须是3/2 + 1，5/2+1，7/2+1，也就是 2，3，4</li></ul> 
     * @return EngineRegionInfos <p>跨地域部署的引擎地域配置详情<br>zk标准版没有跨地域部署，请不要填写<br>zk专业版跨地域部署开启了固定Leader所在地域，需要满足以下条件</p><ul><li>固定Leader所在地域当前仅支持跨两个地域</li><li>leader地域的副本数必须是3/2 + 1，5/2+1，7/2+1，也就是 2，3，4</li></ul>
     */
    public EngineRegionInfo [] getEngineRegionInfos() {
        return this.EngineRegionInfos;
    }

    /**
     * Set <p>跨地域部署的引擎地域配置详情<br>zk标准版没有跨地域部署，请不要填写<br>zk专业版跨地域部署开启了固定Leader所在地域，需要满足以下条件</p><ul><li>固定Leader所在地域当前仅支持跨两个地域</li><li>leader地域的副本数必须是3/2 + 1，5/2+1，7/2+1，也就是 2，3，4</li></ul>
     * @param EngineRegionInfos <p>跨地域部署的引擎地域配置详情<br>zk标准版没有跨地域部署，请不要填写<br>zk专业版跨地域部署开启了固定Leader所在地域，需要满足以下条件</p><ul><li>固定Leader所在地域当前仅支持跨两个地域</li><li>leader地域的副本数必须是3/2 + 1，5/2+1，7/2+1，也就是 2，3，4</li></ul>
     */
    public void setEngineRegionInfos(EngineRegionInfo [] EngineRegionInfos) {
        this.EngineRegionInfos = EngineRegionInfos;
    }

    /**
     * Get <p>zk标准版请填CLOUD_PREMIUM，zk标准版无法选择磁盘类型和磁盘容量，默认为CLOUD_PREMIUM<br>zk专业版可以为：CLOUD_SSD,CLOUD_SSD_PLUS,CLOUD_PREMIUM</p> 
     * @return StorageType <p>zk标准版请填CLOUD_PREMIUM，zk标准版无法选择磁盘类型和磁盘容量，默认为CLOUD_PREMIUM<br>zk专业版可以为：CLOUD_SSD,CLOUD_SSD_PLUS,CLOUD_PREMIUM</p>
     */
    public String getStorageType() {
        return this.StorageType;
    }

    /**
     * Set <p>zk标准版请填CLOUD_PREMIUM，zk标准版无法选择磁盘类型和磁盘容量，默认为CLOUD_PREMIUM<br>zk专业版可以为：CLOUD_SSD,CLOUD_SSD_PLUS,CLOUD_PREMIUM</p>
     * @param StorageType <p>zk标准版请填CLOUD_PREMIUM，zk标准版无法选择磁盘类型和磁盘容量，默认为CLOUD_PREMIUM<br>zk专业版可以为：CLOUD_SSD,CLOUD_SSD_PLUS,CLOUD_PREMIUM</p>
     */
    public void setStorageType(String StorageType) {
        this.StorageType = StorageType;
    }

    /**
     * Get <p>zk标准版请填50，zk标准版无法选择磁盘类型和磁盘容量，磁盘容量默认为50</p> 
     * @return StorageCapacity <p>zk标准版请填50，zk标准版无法选择磁盘类型和磁盘容量，磁盘容量默认为50</p>
     */
    public Long getStorageCapacity() {
        return this.StorageCapacity;
    }

    /**
     * Set <p>zk标准版请填50，zk标准版无法选择磁盘类型和磁盘容量，磁盘容量默认为50</p>
     * @param StorageCapacity <p>zk标准版请填50，zk标准版无法选择磁盘类型和磁盘容量，磁盘容量默认为50</p>
     */
    public void setStorageCapacity(Long StorageCapacity) {
        this.StorageCapacity = StorageCapacity;
    }

    /**
     * Get <p>zk专业版至多有两个盘，且磁盘的容量在50-3200之间<br>如果只有一个磁盘，storageCapacity与storageOption里面的capacity应该一致</p> 
     * @return StorageOption <p>zk专业版至多有两个盘，且磁盘的容量在50-3200之间<br>如果只有一个磁盘，storageCapacity与storageOption里面的capacity应该一致</p>
     */
    public StorageOption [] getStorageOption() {
        return this.StorageOption;
    }

    /**
     * Set <p>zk专业版至多有两个盘，且磁盘的容量在50-3200之间<br>如果只有一个磁盘，storageCapacity与storageOption里面的capacity应该一致</p>
     * @param StorageOption <p>zk专业版至多有两个盘，且磁盘的容量在50-3200之间<br>如果只有一个磁盘，storageCapacity与storageOption里面的capacity应该一致</p>
     */
    public void setStorageOption(StorageOption [] StorageOption) {
        this.StorageOption = StorageOption;
    }

    /**
     * Get <p>ZK引擎实例，可用区分布约束，STRICT:强约束，PERMISSIVE: 弱约束</p> 
     * @return AffinityConstraint <p>ZK引擎实例，可用区分布约束，STRICT:强约束，PERMISSIVE: 弱约束</p>
     */
    public String getAffinityConstraint() {
        return this.AffinityConstraint;
    }

    /**
     * Set <p>ZK引擎实例，可用区分布约束，STRICT:强约束，PERMISSIVE: 弱约束</p>
     * @param AffinityConstraint <p>ZK引擎实例，可用区分布约束，STRICT:强约束，PERMISSIVE: 弱约束</p>
     */
    public void setAffinityConstraint(String AffinityConstraint) {
        this.AffinityConstraint = AffinityConstraint;
    }

    /**
     * Get <p>指定zone id列表</p> 
     * @return ZoneIds <p>指定zone id列表</p>
     */
    public Long [] getZoneIds() {
        return this.ZoneIds;
    }

    /**
     * Set <p>指定zone id列表</p>
     * @param ZoneIds <p>指定zone id列表</p>
     */
    public void setZoneIds(Long [] ZoneIds) {
        this.ZoneIds = ZoneIds;
    }

    /**
     * Get <p>地域特殊标签，用于区分相同地域，不通的业务属性</p> 
     * @return EngineRegionTag <p>地域特殊标签，用于区分相同地域，不通的业务属性</p>
     */
    public String getEngineRegionTag() {
        return this.EngineRegionTag;
    }

    /**
     * Set <p>地域特殊标签，用于区分相同地域，不通的业务属性</p>
     * @param EngineRegionTag <p>地域特殊标签，用于区分相同地域，不通的业务属性</p>
     */
    public void setEngineRegionTag(String EngineRegionTag) {
        this.EngineRegionTag = EngineRegionTag;
    }

    /**
     * Get <p>Zookeeper 环境配置参数列表</p> 
     * @return ZooKeeperConfigInfoList <p>Zookeeper 环境配置参数列表</p>
     */
    public ZooKeeperConfigInfo [] getZooKeeperConfigInfoList() {
        return this.ZooKeeperConfigInfoList;
    }

    /**
     * Set <p>Zookeeper 环境配置参数列表</p>
     * @param ZooKeeperConfigInfoList <p>Zookeeper 环境配置参数列表</p>
     */
    public void setZooKeeperConfigInfoList(ZooKeeperConfigInfo [] ZooKeeperConfigInfoList) {
        this.ZooKeeperConfigInfoList = ZooKeeperConfigInfoList;
    }

    public CreateEngineRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateEngineRequest(CreateEngineRequest source) {
        if (source.EngineType != null) {
            this.EngineType = new String(source.EngineType);
        }
        if (source.EngineVersion != null) {
            this.EngineVersion = new String(source.EngineVersion);
        }
        if (source.EngineProductVersion != null) {
            this.EngineProductVersion = new String(source.EngineProductVersion);
        }
        if (source.EngineRegion != null) {
            this.EngineRegion = new String(source.EngineRegion);
        }
        if (source.EngineName != null) {
            this.EngineName = new String(source.EngineName);
        }
        if (source.TradeType != null) {
            this.TradeType = new Long(source.TradeType);
        }
        if (source.EngineResourceSpec != null) {
            this.EngineResourceSpec = new String(source.EngineResourceSpec);
        }
        if (source.EngineNodeNum != null) {
            this.EngineNodeNum = new Long(source.EngineNodeNum);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.ApolloEnvParams != null) {
            this.ApolloEnvParams = new ApolloEnvParam[source.ApolloEnvParams.length];
            for (int i = 0; i < source.ApolloEnvParams.length; i++) {
                this.ApolloEnvParams[i] = new ApolloEnvParam(source.ApolloEnvParams[i]);
            }
        }
        if (source.EngineTags != null) {
            this.EngineTags = new InstanceTagInfo[source.EngineTags.length];
            for (int i = 0; i < source.EngineTags.length; i++) {
                this.EngineTags[i] = new InstanceTagInfo(source.EngineTags[i]);
            }
        }
        if (source.EngineAdmin != null) {
            this.EngineAdmin = new EngineAdmin(source.EngineAdmin);
        }
        if (source.PrepaidPeriod != null) {
            this.PrepaidPeriod = new Long(source.PrepaidPeriod);
        }
        if (source.PrepaidRenewFlag != null) {
            this.PrepaidRenewFlag = new Long(source.PrepaidRenewFlag);
        }
        if (source.EngineRegionInfos != null) {
            this.EngineRegionInfos = new EngineRegionInfo[source.EngineRegionInfos.length];
            for (int i = 0; i < source.EngineRegionInfos.length; i++) {
                this.EngineRegionInfos[i] = new EngineRegionInfo(source.EngineRegionInfos[i]);
            }
        }
        if (source.StorageType != null) {
            this.StorageType = new String(source.StorageType);
        }
        if (source.StorageCapacity != null) {
            this.StorageCapacity = new Long(source.StorageCapacity);
        }
        if (source.StorageOption != null) {
            this.StorageOption = new StorageOption[source.StorageOption.length];
            for (int i = 0; i < source.StorageOption.length; i++) {
                this.StorageOption[i] = new StorageOption(source.StorageOption[i]);
            }
        }
        if (source.AffinityConstraint != null) {
            this.AffinityConstraint = new String(source.AffinityConstraint);
        }
        if (source.ZoneIds != null) {
            this.ZoneIds = new Long[source.ZoneIds.length];
            for (int i = 0; i < source.ZoneIds.length; i++) {
                this.ZoneIds[i] = new Long(source.ZoneIds[i]);
            }
        }
        if (source.EngineRegionTag != null) {
            this.EngineRegionTag = new String(source.EngineRegionTag);
        }
        if (source.ZooKeeperConfigInfoList != null) {
            this.ZooKeeperConfigInfoList = new ZooKeeperConfigInfo[source.ZooKeeperConfigInfoList.length];
            for (int i = 0; i < source.ZooKeeperConfigInfoList.length; i++) {
                this.ZooKeeperConfigInfoList[i] = new ZooKeeperConfigInfo(source.ZooKeeperConfigInfoList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EngineType", this.EngineType);
        this.setParamSimple(map, prefix + "EngineVersion", this.EngineVersion);
        this.setParamSimple(map, prefix + "EngineProductVersion", this.EngineProductVersion);
        this.setParamSimple(map, prefix + "EngineRegion", this.EngineRegion);
        this.setParamSimple(map, prefix + "EngineName", this.EngineName);
        this.setParamSimple(map, prefix + "TradeType", this.TradeType);
        this.setParamSimple(map, prefix + "EngineResourceSpec", this.EngineResourceSpec);
        this.setParamSimple(map, prefix + "EngineNodeNum", this.EngineNodeNum);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamArrayObj(map, prefix + "ApolloEnvParams.", this.ApolloEnvParams);
        this.setParamArrayObj(map, prefix + "EngineTags.", this.EngineTags);
        this.setParamObj(map, prefix + "EngineAdmin.", this.EngineAdmin);
        this.setParamSimple(map, prefix + "PrepaidPeriod", this.PrepaidPeriod);
        this.setParamSimple(map, prefix + "PrepaidRenewFlag", this.PrepaidRenewFlag);
        this.setParamArrayObj(map, prefix + "EngineRegionInfos.", this.EngineRegionInfos);
        this.setParamSimple(map, prefix + "StorageType", this.StorageType);
        this.setParamSimple(map, prefix + "StorageCapacity", this.StorageCapacity);
        this.setParamArrayObj(map, prefix + "StorageOption.", this.StorageOption);
        this.setParamSimple(map, prefix + "AffinityConstraint", this.AffinityConstraint);
        this.setParamArraySimple(map, prefix + "ZoneIds.", this.ZoneIds);
        this.setParamSimple(map, prefix + "EngineRegionTag", this.EngineRegionTag);
        this.setParamArrayObj(map, prefix + "ZooKeeperConfigInfoList.", this.ZooKeeperConfigInfoList);

    }
}

